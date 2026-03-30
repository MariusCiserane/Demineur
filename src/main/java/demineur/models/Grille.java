package demineur.models;

import java.util.ArrayList;
import java.util.List;
import java.util.Observer;
import java.util.Random;
import java.util.Set;
import java.util.stream.Collectors;

import demineur.models.Case.Cover;
import demineur.models.Case.Value;

import java.util.Observable;
import java.util.HashMap;
import java.util.HashSet;
import java.awt.Dimension;



@SuppressWarnings("deprecation")
public abstract class Grille extends Observable implements Observer {

	protected record Coord(int x, int y) {}
	public enum Type {CARREE, HEXAGONALE}
	public abstract Type getType();

	public int nbLignes, nbColonnes, nbVoisins;
	public Case[][] cases;
	public HashMap<Case, Coord> case2coords;
	public Set<Case> bordure;
	public List<Case> bombes;
	public int nbBombes, nbDrapeaux;

	public Grille() {
		this.nbBombes = 0;
		this.nbDrapeaux = 0;
		this.case2coords = new HashMap<>();
		this.bordure = new HashSet<>();
		this.bombes = new ArrayList<>();
	}

	public Grille (int cote) {
		this(cote, cote);
	}

	public Grille(int nbLignes, int nbColonnes) {
		this();
		this.nbLignes = nbLignes;
		this.nbColonnes = nbColonnes;
		this.cases = new Case[nbLignes][nbColonnes];
	}

	public Dimension getSize() { return new Dimension(this.nbColonnes, this.nbLignes); }

	@Override
	public void update(Observable o, Object arg) {
		setChanged();
		notifyObservers(); //TODO
	}

	public abstract List<Case> getVoisins(Case c);

	public boolean partieGagnee() {
		if (nbBombes == 0) 
			{return false;}
		else if (nbBombes == nbDrapeaux) 
			{for (Case c : bombes) if (c.getCover() != Cover.FLAG) return false;}
		else if (nbBombes == nbDrapeaux + getCasesVides().size()) 
			{for (Case c2 : bombes) if (c2.getCover() != Cover.FLAG && c2.getCover() != Cover.BASIC) return false;}
		else 
			{return false;}
		devoilerGrille();
		String message = "Partie finie !\nNombre de triche : %d\nNombre de bombes : %d".formatted(IA.triche, nbBombes);
		System.out.println(message);
		return true;
	}

	public void poseBombes(float pourcent, Case c)
	{
		this.nbBombes = (int)((float)getNombreDeCase()*pourcent);
		if (this.nbBombes == 0) this.nbBombes = 1;
		else if (this.nbBombes >= getNombreDeCase()-nbVoisins-1) this.nbBombes = getNombreDeCase()-nbVoisins-1;
		
		var indices = new ArrayList<Coord>();
		for (Coord coord : case2coords.values())
			if( coord != null )
				indices.add(coord);
		indices.remove(case2coords.get(c));

		for (Case voisin : getVoisins(c))
			indices.remove(case2coords.get(voisin));

		Random rn = new Random();
		Coord coordCase;
		for (int i = 0; i < this.nbBombes; i++) {
			coordCase = indices.remove(rn.nextInt(indices.size()));
			Case caseBombe = this.cases[coordCase.y()][coordCase.x()];
			caseBombe.setValue(Value.BOMB);
			bombes.add(caseBombe);
			for (Case caseTmp : getVoisins(caseBombe)) 
			{
				try {
					caseTmp.incrementValue(nbVoisins+1);
				} catch (Exception e) {
					System.out.println();
					System.out.println(e.getMessage());
					System.out.println(caseTmp.getValue());
					System.out.println(case2coords.get(caseTmp));
					System.out.println();
					for (Case caseTmp2 : getVoisins(caseTmp)) System.out.println(case2coords.get(caseTmp2));
				}
			}
		}
	}

	public void propagation(Case c) {
		c.decouvrirCase();
		majBordureSuppr(c);
		if (c.getValue() != Value.VIDE) {
			if (!getVoisinsNonDecouverts(c).get("noflags").isEmpty()) bordure.add(c);
			return;
		}
		for (Case caseTmp : getVoisins(c)) if (!caseTmp.estVisible()) propagation(caseTmp);
	}

	public void devoilerGrille() {
		for (Case c : case2coords.keySet()) {
			if (c.estVisible()) continue;
			if (c.getCover() == Cover.FLAG) {
				if (c.getValue() == Value.BOMB) continue;
				c.setValue(Value.CROSSED_BOMB);
			}
			c.decouvrirCase();
		}
	}

	public List<Case> getCasesVides() {
		return case2coords.keySet().stream().filter(c -> c.getCover() == Cover.BASIC).toList();
	}

	public void majBordureSuppr(Case c) {
		for (Case caseTmp : getVoisins(c)) if (bordure.contains(caseTmp) && getVoisinsNonDecouverts(caseTmp).get("noflags").isEmpty()) bordure.remove(caseTmp);
	}

	public void majBordureAdd(Case c) {
		for (Case caseTmp : getVoisins(c)) if (!bordure.contains(caseTmp) && caseTmp.estVisible()) bordure.add(caseTmp);
	}

	public HashMap<String, List<Case>> getVoisinsNonDecouverts(Case c) {
		var result = new HashMap<String, List<Case>>();
		var voisins = getVoisins(c);
		result.put("noflags", voisins.stream().filter(cTmp -> !cTmp.estVisible() && cTmp.getCover() != Case.Cover.FLAG).collect(Collectors.toList()));
		result.put("flags", voisins.stream().filter(cTmp -> !cTmp.estVisible() && cTmp.getCover() == Case.Cover.FLAG).collect(Collectors.toList()));
		return result;
		// return getVoisins(c).stream().filter(cTmp -> !cTmp.estVisible() && cTmp.getCover() != Case.Cover.FLAG).collect(Collectors.toList());
	}

	public int getNombreDeCase() { return case2coords.size(); }
}

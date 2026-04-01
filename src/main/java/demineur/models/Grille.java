package demineur.models;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Set;

import demineur.models.Case.Cover;
import demineur.models.Case.Value;

import java.util.Observable;
import java.util.HashMap;
import java.util.HashSet;
import java.awt.Dimension;



@SuppressWarnings("deprecation")
public abstract class Grille extends Observable {

	protected record Coord(int x, int y) {}
	public enum Type {CARREE, HEXAGONALE}
	public abstract Type getType();

	public int nbLignes, nbColonnes;
	public int nbBombes, nbDrapeaux;
	public int nbVoisins;
	public Case[][] cases;
	public Set<Case> bordure;
	protected HashMap<Case, Coord> case2coords;
	protected List<Case> bombes;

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

	public void update() {
		setChanged();
		notifyObservers();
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
		String message = "Partie gagnée !\nAides nécessaires : %d\nNombre d'aides total : %d\nScore : %d/%d".formatted(IA.triche, IA.appel, nbBombes, nbBombes);
		System.out.println(message);
		return true;
	}

	public void poseBombes(float remplissage, Case c)
	{
		this.nbBombes = (int)((float)getNombreDeCase()*remplissage);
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

	public int devoilerGrille() {
		int nbBombesTrouvees = 0;
		for (Case c : case2coords.keySet()) {
			if (c.estVisible()) continue;
			if (c.getCover() == Cover.FLAG) {
				if (c.getValue() == Value.BOMB)
				{
					nbBombesTrouvees++;
					continue;
				}
				c.setValue(Value.CROSSED_BOMB);
			}
			c.decouvrirCase();
		}
		return nbBombesTrouvees;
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

	public void afficherBordure() {
		for (Case cTmp : bordure) cTmp.setCover(Cover.QUESTION);
	}

	public void cacherBordure() {
		for (Case cTmp : bordure) cTmp.decouvrirCase();
	}

	public HashMap<String, List<Case>> getVoisinsNonDecouverts(Case c) {
		var result = new HashMap<String, List<Case>>();
		var voisins = getVoisins(c);
		result.put("noflags", voisins.stream().filter(cTmp -> !cTmp.estVisible() && cTmp.getCover() != Case.Cover.FLAG).toList());
		result.put("flags", voisins.stream().filter(cTmp -> !cTmp.estVisible() && cTmp.getCover() == Case.Cover.FLAG).toList());
		return result;
	}

	public int getNombreDeCase() { return case2coords.size(); }
}

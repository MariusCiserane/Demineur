package demineur.models;

import java.util.ArrayList;
import java.util.List;
import java.util.Observer;
import java.util.Random;

import demineur.models.Case.Cover;
import demineur.models.Case.Value;

import java.util.Observable;
import java.util.HashMap;

import java.awt.Dimension;



@SuppressWarnings("deprecation")
public abstract class Grille extends Observable implements Observer {

	protected record Coord(int x, int y) {}
	public enum Type {CARREE, HEXAGONALE}
	public abstract Type getType();

	public int nbLignes, nbColonnes, nbVoisins;
	public Case[][] cases;
	public HashMap<Case, Coord> case2coords;
	public int nbBombes;

	public Grille() {}

	public Grille (int cote) {
		this(cote, cote);
	}

	public Grille(int nbLignes, int nbColonnes) {
		this.nbBombes = 0;
		this.nbLignes = nbLignes;
		this.nbColonnes = nbColonnes;
		this.cases = new Case[nbLignes][nbColonnes];
		this.case2coords = new HashMap<>();
	}

	public Dimension getSize() { return new Dimension(this.nbColonnes, this.nbLignes); }

	@Override
	public void update(Observable o, Object arg) {
		setChanged();
		notifyObservers(); //TODO
	}

	public abstract List<Case> getVoisins(Case c);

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
			this.cases[coordCase.y()][coordCase.x()].setValue(Value.BOMB);
			for (Case caseTmp : getVoisins(this.cases[coordCase.y()][coordCase.x()])) 
			{
				try {
					caseTmp.incrementValue(nbVoisins+1);
				} catch (Exception e) {
					System.out.println(e.getMessage());
					System.out.println(case2coords.get(caseTmp));
					System.out.println();
					for (Case caseTmp2 : getVoisins(caseTmp)) System.out.println(case2coords.get(caseTmp2));
				}
			}
		}
	}

	public void propagation(Case c) {
		c.decouvrirCase();
		if (c.getValue() != Value.VIDE) return;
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

	public int getNombreDeCase() { return case2coords.size(); }
}

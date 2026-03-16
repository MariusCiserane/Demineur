package demineur.models;

import java.util.ArrayList;
import java.util.Observer;
import java.util.Random;

import demineur.models.Case.Cover;
import demineur.models.Case.Value;

import java.util.Observable;
import java.util.HashMap;

import java.awt.Dimension;

public abstract class Grille extends Observable implements Observer {

	protected record Coord(int x, int y) {}
	public enum Type {CARREE, HEXAGONALE}
	public abstract Type getType();

	public int nbLignes, nbColonnes;
	public Case[][] cases;
	public HashMap<Case, Coord> case2coords;
	public int nbBombes;

	public Grille () {
		this(10, 10);
	}

	public Grille (int cote) {
		this(cote, cote);
	}

	public Grille(int nbLignes, int nbColonnes) {
		this.nbBombes = 0;
		this.nbLignes = nbLignes;
		this.nbColonnes = nbColonnes;
		this.cases = new Case[nbLignes][nbColonnes];
		this.case2coords = new HashMap<>();

		for(int y=0; y < nbLignes; y++) {
			for(int x=0; x < nbColonnes; x++)
			{
				var c = new Case();
				c.addObserver(this);
				this.cases[y][x] = c;
				this.case2coords.put(c, new Coord(x, y));
			}
		}
	}

	public Dimension getSize() { return new Dimension(this.nbColonnes, this.nbLignes); }

	@Override
	public void update(Observable o, Object arg) {
		setChanged();
		notifyObservers();
	}

	public abstract ArrayList<Case> getVoisins(Case c);

	public void poseBombes(float pourcent, Case c)
	{
		this.nbBombes = (int)((float)getNombreDeCase()*pourcent);
		if (this.nbBombes == 0) this.nbBombes = 1;
		
		ArrayList<Integer> indices = new ArrayList<>();
		Coord coordTmp, coord = case2coords.get(c);
		Integer ind = coord.y()*nbColonnes + coord.x();
		for (int i = 0; i < getNombreDeCase(); i++) indices.add(i);
		indices.remove(ind);
		for (Case caseTmp : getVoisins(c)) {
			coordTmp = case2coords.get(caseTmp);
			ind = coordTmp.y()*nbColonnes + coordTmp.x();
			indices.remove(ind);
		}

		Random rn = new Random();
		int numCase;
		for (int i = 0; i < this.nbBombes; i++) {
			numCase = indices.remove(rn.nextInt(indices.size()));
			this.cases[numCase/nbColonnes][numCase%nbColonnes].setValue(Value.BOMB);
			for (Case caseTmp : getVoisins(this.cases[numCase/nbColonnes][numCase%nbColonnes])) caseTmp.incrementValue();
		}
	}

	public void propagation(Case c) {
		c.decouvrirCase();
		if (c.getValue() != Value.VIDE) return;
		for (Case caseTmp : getVoisins(c)) if (!caseTmp.estVisible()) propagation(caseTmp);
	}

	public void devoilerGrille() {
		for(int y=0; y < nbLignes; y++) {
			for(int x=0; x < nbColonnes; x++)
			{
				var c = this.cases[y][x];
				if (c.estVisible()) continue;
				if (c.getCover() == Cover.FLAG) {
					if (c.getValue() == Value.BOMB) continue;
					c.setValue(Value.CROSSED_BOMB);
				}
				c.decouvrirCase();
			}
		}
	}

	public long getNombreDeCase() { return nbLignes * nbColonnes; }
}

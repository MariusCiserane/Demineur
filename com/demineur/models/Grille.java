package com.demineur.models;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Observer;
import java.util.Observable;

import java.awt.Dimension;
import java.awt.Point;
import javax.swing.ImageIcon;

public abstract class Grille extends Observable implements Observer {

	public enum Type {
		CARREE, HEXAGONALE
	}
	public abstract Type getType();

	public int nbLignes, nbColonnes;
	public Case[][] cases;

	public Grille () {
		this(10, 10);
	}

	public Grille(int nbLignes, int nbColonnes) {
		this.nbLignes = nbLignes;
		this.nbColonnes = nbColonnes;
		this.cases = new Case[nbLignes][nbColonnes];

		for(int y=0; y < nbLignes; y++) {
			for(int x=0; x < nbColonnes; x++)
			{
				var c = new Case(x, y);
				c.addObserver(this);
				this.cases[y][x] = c;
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

	public void poseBombes()
	{
		;
	}

	public long getNombreDeCase() { return nbLignes * nbColonnes; }
}

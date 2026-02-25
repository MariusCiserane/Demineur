package com.demineur.models;

import java.awt.Point;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

import javax.swing.ImageIcon;

public abstract class Grille {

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
	}

	public abstract ArrayList<Case> getVoisins(Case c);

	public void poseBombes()
	{
		;
	}

	public long getNombreDeCase() { return nbLignes * nbColonnes; }
}

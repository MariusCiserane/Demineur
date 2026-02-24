package com.demineur.models;

import java.awt.Point;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

import javax.swing.ImageIcon;

public abstract class Grille implements Iterable<Case> {

	public enum Type {
		CARREE, HEXAGONALE
	}

	public int nbLignes, nbColonnes;
	public Case[][] cases;
	public HashMap<Case, Point> coordonnees;
	public HashMap<Case.Asset, ImageIcon> icons;

	public Grille () {
		this(10, 10);
	}

	public Grille(int nbLignes, int nbColonnes) {
		this.nbLignes = nbLignes;
		this.nbColonnes = nbColonnes;
		this.cases = new Case[nbLignes][nbColonnes];
		this.coordonnees = new HashMap<>();
		this.icons = new HashMap<>();
		chargerAssets();
	}

	protected abstract void chargerAssets();

	public abstract ArrayList<Case> getVoisins(Case c);

	public void poseBombes()
	{
		;
	}

	public long getNombreDeCase() { return nbLignes * nbColonnes; }

	public abstract Iterator<Case> iterator();
}

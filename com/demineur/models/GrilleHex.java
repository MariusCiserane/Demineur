package com.demineur.models;

import java.util.ArrayList;
import java.util.Iterator;

public class GrilleHex extends Grille {

	public GrilleHex(int nbLignes, int nbColonnes) {
		super(nbLignes, nbColonnes);
	}

	protected void chargerAssets() {}

	public ArrayList<Case> getVoisins(Case c) {
		return null;
	}

	public void poseBombes() {
		
	}

	public Iterator<Case> iterator() {return null;}
}


package com.demineur.models;

import java.util.ArrayList;

public class GrilleHex extends Grille {

	@Override
	public Type getType() { return Type.HEXAGONALE; }

	public GrilleHex(int nbLignes, int nbColonnes) {
		super(nbLignes, nbColonnes);
	}

	@Override
	public ArrayList<Case> getVoisins(Case c) {
		return null;
	}
}


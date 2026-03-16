package demineur.models;

import java.util.ArrayList;
import java.util.HashMap;

public class GrilleHex extends Grille {

	@Override
	public Type getType() { return Type.HEXAGONALE; }

	public GrilleHex(int cote) {
		this.nbBombes = 0;
		this.nbLignes = 2*cote-1;
		this.nbColonnes = 2*cote-1;
		this.cases = new Case[nbLignes][nbColonnes];
		this.case2coords = new HashMap<>();

		for(int y=0; y < cote; y++) {
			int x = 0;
			for(; x < y/2; x++) {this.cases[y][x] = null;}
			for(; x < y/2 + nbColonnes-y; x++)
			{
				var c = new Case();
				c.addObserver(this);
				this.cases[y][x] = c;
				this.case2coords.put(c, new Coord(x, y));
			}
			for(; x < nbColonnes; x++) {this.cases[y][x] = null;}
		}
	}

	public GrilleHex(int nbLignes, int nbColonnes) {
		this(Math.min(nbLignes, nbColonnes));
	}

	@Override
	public ArrayList<Case> getVoisins(Case c) {
		return null;
	}
}
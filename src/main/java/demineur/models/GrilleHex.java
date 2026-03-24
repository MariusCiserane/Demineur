package demineur.models;

import java.util.ArrayList;
import java.util.HashMap;

public class GrilleHex extends Grille {

	private int cote;

	@Override
	public Type getType() { return Type.HEXAGONALE; }

	public GrilleHex(int cote) {
		this.cote = cote;
		this.nbBombes = 0;
		this.nbLignes = 2*cote-1;
		this.nbColonnes = 2*cote-1;
		this.cases = new Case[this.nbLignes][this.nbColonnes];
		this.case2coords = new HashMap<>();
		this.nbVoisins = 6;

		for(int y=0; y < cote; y++) {
			int x = 0, Y1 = cote-1+y, Y2 = cote-1-y;
			for(; x < y/2; x++) {
				this.cases[Y1][x] = null;
				this.cases[Y2][x] = null;
			}
			for(; x < y/2 + this.nbColonnes-y; x++)
			{
				Case c = new Case(), c2 = new Case();
				c.addObserver(this);
				c2.addObserver(this);
				this.cases[Y1][x] = c;
				this.cases[Y2][x] = c2;
				this.case2coords.put(c, new Coord(x, Y1));
				this.case2coords.put(c2, new Coord(x, Y2));
			}
			for(; x < this.nbColonnes; x++) {
				this.cases[Y1][x] = null;
				this.cases[Y2][x] = null;
			}
		}
	}

	public GrilleHex(int nbLignes, int nbColonnes) {
		this(Math.min(nbLignes, nbColonnes));
	}

	@Override
	public ArrayList<Case> getVoisins(Case c) {
		Coord coord = case2coords.get(c);
		int min_x = Math.max(coord.x()-1, 0)
		  , min_y = Math.max(coord.y()-1, 0)
		  , max_x = Math.min(coord.x()+1, nbColonnes-1)
		  , max_y = Math.min(coord.y()+1, nbLignes  -1);
		var result = new ArrayList<Case>();
		// cote pair -> -1 sur les impairs ; cote impair -> -1 pair
		for(int y=min_y; y <= max_y; y++)
			for(int x=min_x; x <= max_x; x++)
				if (this.cases[y][x] != null) {
					switch (coord.y()%2) {
						case 0:
							if (y != coord.y() && (cote%2==0 && x == coord.x()-1 || cote%2==1 && x == coord.x()+1)) break;
							result.add(cases[y][x]);
							break;
						case 1:
							if (y != coord.y() && (cote%2==0 && x == coord.x()+1 || cote%2==1 && x == coord.x()-1)) break;
							result.add(cases[y][x]);
							break;
					}
				}
		result.remove(c);
		return result;
	}
}
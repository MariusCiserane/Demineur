package demineur.models;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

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

		int offset = (cote % 2 == 0) ? 1 : 0;
		for(int y=1; y < cote; y++)
		{
			int y1 = cote-1-y, y2 = cote-1+y;

			int x = 0;
			for(; x < (y+offset)/2; x++)
				this.cases[y1][x] = this.cases[y2][x] = null;

			for(; x < (y+offset)/2 + this.nbColonnes-y; x++)
			{
				Case c1 = new Case()
				   , c2 = new Case();
				c1.addObserver(this);
				c2.addObserver(this);
				this.cases[y1][x] = c1;
				this.cases[y2][x] = c2;
				this.case2coords.put(c1, new Coord(x, y1));
				this.case2coords.put(c2, new Coord(x, y2));
			}
			for(; x < this.nbColonnes; x++)
				this.cases[y1][x] = this.cases[y2][x] = null;
		}
		for(int x=0; x < nbColonnes; x++)
		{
			Case c = new Case();
			c.addObserver(this);
			this.cases[cote-1][x] = c;
			this.case2coords.put(c, new Coord(x, cote-1));
		}
	}

	public GrilleHex(int nbLignes, int nbColonnes) {
		this(Math.min(nbLignes, nbColonnes));
	}

	@Override
	public List<Case> getVoisins(Case c)
	{
		Coord coord = case2coords.get(c);
		int offset = (coord.y() % 2 == 0) ? 1 : 0;
		return List.of(
			 new Coord(coord.x()       +1, coord.y()  )
			,new Coord(coord.x()-offset  , coord.y()-1)
			,new Coord(coord.x()-offset+1, coord.y()-1)
			,new Coord(coord.x()       -1, coord.y()  )
			,new Coord(coord.x()-offset  , coord.y()+1)
			,new Coord(coord.x()-offset+1, coord.y()+1)
		).stream()
		 .filter(co -> 0 <= co.x() && co.x() < nbColonnes && 0 <= co.y() && co.y() < nbLignes)
		 .map(co -> this.cases[co.y()][co.x()])
		 .filter(Objects::nonNull)
		 .collect(Collectors.toList());
	}
}

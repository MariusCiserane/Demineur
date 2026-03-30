package demineur.models;

import java.util.ArrayList;
import java.util.List;
import java.lang.Math;

public class GrilleCarree extends Grille {

	@Override
	public Type getType() { return Type.CARREE; }

	public GrilleCarree(int nbLignes, int nbColonnes) {
		super(nbLignes, nbColonnes);
		this.nbVoisins = 8;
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

	@Override
	public List<Case> getVoisins(Case c) {
		Coord coord = case2coords.get(c);
		int min_x = Math.max(coord.x()-1, 0)
		  , min_y = Math.max(coord.y()-1, 0)
		  , max_x = Math.min(coord.x()+1, nbColonnes-1)
		  , max_y = Math.min(coord.y()+1, nbLignes  -1);
		var result = new ArrayList<Case>();
		for(int y=min_y; y <= max_y; y++)
			for(int x=min_x; x <= max_x; x++)
				result.add(this.cases[y][x]);
		result.remove(c);
		return result;
	}
}

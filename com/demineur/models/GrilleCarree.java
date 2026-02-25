package com.demineur.models;

import java.awt.Point;
import java.util.ArrayList;
import java.util.Iterator;
import java.lang.Math;

public class GrilleCarree extends Grille {

	@Override
	public Type getType() { return Type.CARREE; }

	public GrilleCarree(int nbLignes, int nbColonnes) {
		super(nbLignes, nbColonnes);
	}

	@Override
	public ArrayList<Case> getVoisins(Case c) {
		int min_x = Math.max(c.getX()-1, 0)
		  , min_y = Math.max(c.getY()-1, 0)
		  , max_x = Math.min(c.getX()+1, nbColonnes-1)
		  , max_y = Math.min(c.getY()+1, nbLignes  -1);
		var result = new ArrayList<Case>();
		for(int y=min_y; y <= max_y; y++)
			for(int x=min_x; x <= max_x; x++)
				result.add(this.cases[y][x]);
		result.remove(c);
		return result;
	}
}

package com.demineur.models;

import java.awt.Point;
import java.util.Observable;

public class Jeu extends Observable {
	public int i, j;
	public boolean rightClickPressed;
	public Grille grille;

	public Jeu(int lignes, int colonnes, Grille.Type typeGrille) {
		switch (typeGrille) {
			case CARREE    : this.grille = new GrilleCarree(lignes, colonnes); break;
			case HEXAGONALE: this.grille = new GrilleHex(lignes, colonnes)   ; break;
			default: assert false: "Type de grille inconnu !";
		}

		for(int y=0; y < this.grille.nbLignes; y++) {
			for(int x=0; x < this.grille.nbColonnes; x++) {
				this.grille.cases[y][x] = new Case(x, y, Case.Value.VIDE, Case.Cover.BASIC);
			}
		}
	}

	// public void onClick(Case c, boolean isRightClick)
	// {
	// 	if( c.cover != null )
	// 	{
	// 		if( jeu.rightClickPressed )
	// 			c.cover = switch( c.cover ) {
	// 				case BASIC    -> Case.Cover.FLAG;
	// 				case FLAG     -> Case.Cover.QUESTION;
	// 				case QUESTION -> Case.Cover.BASIC;
	// 			};
	// 		else if( !c.cover.equals(Case.Cover.FLAG) )
	// 			c.cover = null;
	// 	}
	// }
	// @Override
	// public void update(Observable o, Object arg);


}

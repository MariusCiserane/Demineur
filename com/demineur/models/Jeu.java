package com.demineur.models;

import java.awt.Point;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.Observable;

import com.demineur.views.GrilleView;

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

	public void onClickObserver(GrilleView view)
	{
		view.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e)
			{
				if( e.getID() != MouseEvent.MOUSE_CLICKED )
					return;

				boolean isRightClick;
				if( e.getButton() == MouseEvent.BUTTON3 )
					isRightClick = true;
				else if( e.getButton() == MouseEvent.BUTTON1 && (e.getModifiersEx() & MouseEvent.CTRL_DOWN_MASK)!=0 )
					isRightClick = true;
				else if( e.getButton() == MouseEvent.BUTTON1 )
					isRightClick = false;
				else return;

				Case c = ((GrilleView)e.getSource()).resolveClick(e.getX(), e.getY());
				if( c == null ) return;

				if( c.cover == null )
					return;
				else if( isRightClick )
					c.cover = switch( c.cover ) {
						case BASIC    -> Case.Cover.FLAG;
						case FLAG     -> Case.Cover.QUESTION;
						case QUESTION -> Case.Cover.BASIC;
					};
				else if( !c.cover.equals(Case.Cover.FLAG) )
					c.cover = null;
			}
		});
	}


	// @Override
	// public void update(Observable o, Object arg);
}

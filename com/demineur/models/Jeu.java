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

				if( c.getCover() == null )
					return;
				else if( isRightClick )
					c.setCover(switch( c.getCover() ) {
						case BASIC    -> Case.Cover.FLAG;
						case FLAG     -> Case.Cover.QUESTION;
						case QUESTION -> Case.Cover.BASIC;
					});
				else if( !c.getCover().equals(Case.Cover.FLAG) )
					c.setCover(null);
			}
		});
	}


	// @Override
	// public void update(Observable o, Object arg);
}

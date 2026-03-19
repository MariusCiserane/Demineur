package demineur.models;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import demineur.models.Case.Value;
import demineur.views.GrilleView;

public class Jeu {
	public Grille grille;
	private float remplissage;

	public Jeu() {
		this(10, 10, Grille.Type.CARREE, 0.2f);
	}

	public Jeu(float remplissage) {
		this(10, 10, Grille.Type.CARREE, remplissage);
	}

	public Jeu(Grille.Type typeGrille) {
		this(10, 10, typeGrille, 0.2f);
	}

	public Jeu(int cote, Grille.Type typeGrille) {
		this(cote, cote, typeGrille, 0.2f);
	}

	public Jeu(Grille.Type typeGrille, float remplissage) {
		this(10, 10, typeGrille, remplissage);
	}

	public Jeu(int lignes, int colonnes, Grille.Type typeGrille) {
		this(lignes, colonnes, typeGrille, 0.2f);
	}

	public Jeu(int cote, Grille.Type typeGrille, float remplissage) {
		this(cote, cote, typeGrille, remplissage);
	}

	public Jeu(int lignes, int colonnes, Grille.Type typeGrille, float remplissage) {
		if (remplissage > 0) {
			if (remplissage <= 1) this.remplissage = remplissage;
			else if (remplissage <= 100) this.remplissage = remplissage/100;
			else this.remplissage = 0.2f;
		} else this.remplissage = 0.2f;
		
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

				if( c.estVisible() )
					return;
				else if( isRightClick )
					c.setCover(switch( c.getCover() ) {
						case BASIC    -> (grille.nbBombes != 0) ? Case.Cover.FLAG:Case.Cover.BASIC;
						case FLAG     -> Case.Cover.QUESTION;
						case QUESTION -> Case.Cover.BASIC;
					});
				else if( !c.getCover().equals(Case.Cover.FLAG) ) {
					if ( grille.nbBombes == 0 ) grille.poseBombes(remplissage, c);
					if ( c.getValue() == Value.BOMB) {
						c.setValue(Value.RED_BOMB);
						grille.devoilerGrille();
					}
					grille.propagation(c);
				}
			}
		});
	}
}

package demineur.models;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import demineur.models.Case.Cover;
import demineur.models.Case.Value;
import demineur.views.GrilleView;

public class Jeu {
	public Grille grille;
	private float remplissage;
	private boolean test = false, enCours = true;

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
				if( !enCours || e.getID() != MouseEvent.MOUSE_CLICKED )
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

				if( c.estVisible() || grille.bordure.contains(c) && c.getCover() == Cover.QUESTION)
				{
					if (isRightClick) {
						if (test) for (Case cTmp : grille.bordure) cTmp.decouvrirCase();
						else for (Case cTmp : grille.bordure) cTmp.setCover(Cover.QUESTION);
						test = !test;
						return;
					} else IA.jouerCoup(grille);
				}
				else if( isRightClick )
					switch (c.getCover()) {
						case BASIC:
							c.setCover((grille.nbBombes != 0) ? Cover.FLAG:Cover.BASIC);
							grille.majBordureSuppr(c);
							grille.nbDrapeaux++;
							break;
						case FLAG:
							c.setCover(Cover.QUESTION);
							grille.nbDrapeaux--;
						case QUESTION:
							c.setCover(Cover.BASIC);
							grille.majBordureAdd(c);
					}
				else if( !c.getCover().equals(Cover.FLAG) ) 
				{
					if ( grille.nbBombes == 0 ) grille.poseBombes(remplissage, c);
					if ( c.getValue() == Value.BOMB) {
						c.setValue(Value.RED_BOMB);
						grille.devoilerGrille();
					}
					grille.propagation(c);
				}

				enCours = !grille.partieGagnee();
			}
		});
	}
}

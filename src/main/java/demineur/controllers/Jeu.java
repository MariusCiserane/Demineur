package demineur.controllers;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.Random;

import demineur.models.Case;
import demineur.models.Grille;
import demineur.models.GrilleCarree;
import demineur.models.GrilleHex;
import demineur.models.IA;
import demineur.models.Case.Cover;
import demineur.models.Case.Value;
import demineur.views.GrilleView;

public class Jeu {

	public enum Difficulté {
		FACILE, MOYENNE, DIFFICILE
	}

	private static final int TAILLE_AUTO = -100;

	public Grille grille;
	private float remplissage;
	private boolean bordureOn = false;
	private boolean enCours = true;

	public Jeu() {
		this(TAILLE_AUTO, TAILLE_AUTO, Grille.Type.CARREE, Difficulté.FACILE);
	}

	public Jeu(Difficulté difficulté) {
		this(TAILLE_AUTO, TAILLE_AUTO, Grille.Type.CARREE, difficulté);
	}

	public Jeu(Grille.Type typeGrille) {
		this(TAILLE_AUTO, TAILLE_AUTO, typeGrille, Difficulté.FACILE);
	}

	public Jeu(int cote, Grille.Type typeGrille) {
		this(cote, cote, typeGrille, Difficulté.FACILE);
	}

	public Jeu(Grille.Type typeGrille, Difficulté difficulté) {
		this(TAILLE_AUTO, TAILLE_AUTO, typeGrille, difficulté);
	}

	public Jeu(int lignes, int colonnes, Grille.Type typeGrille) {
		this(lignes, colonnes, typeGrille, Difficulté.FACILE);
	}

	public Jeu(int cote, Grille.Type typeGrille, Difficulté difficulté) {
		this(cote, cote, typeGrille, difficulté);
	}

	public Jeu(int lignes, int colonnes, Grille.Type typeGrille, Difficulté difficulté) {
		Random rn = new Random();
		if (lignes == TAILLE_AUTO && colonnes == TAILLE_AUTO) {
			int cote = 1;
			switch (difficulté) {
				case FACILE:
					cote = (typeGrille == Grille.Type.CARREE) ? rn.nextInt(4, 7):rn.nextInt(3, 6);
					break;
				case MOYENNE:
					cote = (typeGrille == Grille.Type.CARREE) ? rn.nextInt(7, 15):rn.nextInt(6, 8);
					break;
				case DIFFICILE:
					cote = (typeGrille == Grille.Type.CARREE) ? rn.nextInt(15, 21):rn.nextInt(8, 11);
					break;
			}
			lignes = colonnes = cote;
		}
		switch (difficulté) {
			case FACILE:
				this.remplissage = (typeGrille == Grille.Type.CARREE) ? rn.nextFloat(0.2f, 0.3f):rn.nextFloat(0.2f, 0.4f);
				break;
			case MOYENNE:
				this.remplissage = (typeGrille == Grille.Type.CARREE) ? rn.nextFloat(0.3f, 0.5f):rn.nextFloat(0.1f, 0.3f);
				break;
			case DIFFICILE:
				this.remplissage = (typeGrille == Grille.Type.CARREE) ? rn.nextFloat(0.5f, 0.7f):rn.nextFloat(0.4f, 0.6f);
				break;
		}
		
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
				if( c == null || !isRightClick && c.getCover() == Cover.FLAG) return;

				if (bordureOn) {
					grille.cacherBordure();
					if (!c.estVisible()) bordureOn = false;
				}

				if( c.estVisible() )
				{
					if (isRightClick) 
					{
						if (!bordureOn) grille.afficherBordure();
						bordureOn = !bordureOn;
						grille.update();
						return;
					} 
					else {
						bordureOn = false;
						IA.jouerCoup(grille);
					}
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
				else
				{
					if ( grille.nbBombes == 0 ) grille.poseBombes(remplissage, c);
					if ( c.getValue() == Value.BOMB) {
						c.setValue(Value.RED_BOMB);
						int nbBombesTrouvees = grille.devoilerGrille();
						String message = "Partie perdue !\nAides nécessaires : %d\nNombre d'aides total : %d\nScore : %d/%d".formatted(IA.triche, IA.appel, nbBombesTrouvees, grille.nbBombes);
						System.out.println(message);
					}
					grille.propagation(c);
				}
				
				enCours = !grille.partieGagnee();
				grille.update();
			}
		});
	}
}

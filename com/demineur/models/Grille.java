import java.util.ArrayList;

import javax.swing.JLabel;

public abstract class Grille {

	public enum Type {
		CARREE, HEXAGONALE
	}

	public int nbLignes, nbColonnes;
	public JLabel[][] grille;

	public Grille () {
		this(10, 10);
	}

	public Grille(int nbLignes, int nbColonnes) {
		this.nbLignes = nbLignes;
        this.nbColonnes = nbColonnes;
		this.grille = new JLabel[nbLignes][nbColonnes];
	}

	public abstract ArrayList<Case> getVoisins(Case c);

	public abstract void poseBombes();
}

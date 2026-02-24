import java.util.ArrayList;

import javax.swing.JLabel;

public class GrilleCarree extends Grille {

	public JLabel[][] grille;

	public GrilleCarree(int nbLignes, int nbColonnes) {
		super(nbLignes, nbColonnes);
	}

	public ArrayList<Case> getVoisins(Case c) {
		return null;
	}

	public void poseBombes() {

	}
}

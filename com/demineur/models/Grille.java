import java.util.ArrayList;

public abstract class Grille {

	public enum Type {
		CARREE, HEXAGONALE
	}

	public int nbLignes, nbColonnes;
	public Case[][] grille;

	public Grille () {
		this(10, 10);
	}

	public Grille(int nbLignes, int nbColonnes) {
		this.nbLignes = nbLignes;
        this.nbColonnes = nbColonnes;
		this.grille = new Case[nbLignes][nbColonnes];
	}

	public abstract ArrayList<Case> getVoisins(Case c);

	public abstract void poseBombes();
}

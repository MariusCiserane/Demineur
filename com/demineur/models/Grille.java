import java.util.ArrayList;

public abstract class Grille {

	public enum Type {
		CARREE, HEXAGONALE
	}

	public int nbLignes, nbColonnes;

	public Grille () {}

	public Grille(int nbLignes, int nbColonnes) {
		this.nbLignes = nbLignes;
        this.nbColonnes = nbColonnes;
	}

	public abstract ArrayList<Case> getVoisins(Case c);

	public abstract void poseBombes();
}

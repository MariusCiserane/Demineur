import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

import javax.swing.ImageIcon;

public abstract class Grille implements Iterable<Case> {

	public enum Type {
		CARREE, HEXAGONALE
	}

	public int nbLignes, nbColonnes;
	public Case[][] grille;
	public HashMap<Integer, ImageIcon> icons;

	public Grille () {
		this(10, 10);
	}

	public Grille(int nbLignes, int nbColonnes) {
		this.icons = new HashMap<>();
		this.nbLignes = nbLignes;
        this.nbColonnes = nbColonnes;
		this.grille = new Case[nbLignes][nbColonnes];
		chargerAssets();
	}

	protected abstract void chargerAssets();

	public abstract ArrayList<Case> getVoisins(Case c);

	public void poseBombes()
	{
		;
	}

	public long getNombreDeCase() { return nbLignes * nbColonnes; }

	public abstract Iterator<Case> iterator();
}
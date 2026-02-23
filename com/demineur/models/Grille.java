import java.util.ArrayList;

public interface Grille {

	public enum Type {
		CARREE, HEXAGONALE
	}

	ArrayList<Case> getVoisins(Case c);

	void poseBombes();
}

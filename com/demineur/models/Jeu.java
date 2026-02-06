import java.util.Observable;

public class Jeu extends Observable {
	public int i, j;

	public void set(int _i, int _j) {
		this.i = _i;
		this.j = _j;
		setChanged();
		notifyObservers();
	}
}

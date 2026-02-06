import java.util.Observable;

public class Jeu extends Observable {
    public int nbLignes, nbColonnes;
    public int i, j;

    public Jeu(int lignes, int colonnes) {
        this.nbLignes = lignes;
        this.nbColonnes = colonnes;
    }

    public void set(int _i, int _j) {
        this.i = _i;
        this.j = _j;
        setChanged();
        notifyObservers();
    }
}
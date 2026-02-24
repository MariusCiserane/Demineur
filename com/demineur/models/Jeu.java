import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.Observable;

import javax.swing.SwingUtilities;

public class Jeu extends Observable {
    public int i, j;
	public boolean rightClickPressed;
    public Grille grille;

    public Jeu(int lignes, int colonnes, Grille.Type typeGrille) {
        switch (typeGrille) {
            case CARREE:
                grille = new GrilleCarree(lignes, colonnes);
                break;

            case HEXAGONALE:
                grille = new GrilleHex(lignes, colonnes);
                break;
        
            default:
                assert true: "Type inconnu !";
                break;
        }
		initGrille();
    }

	private void initGrille() {
		for (int x = 0; x < grille.nbLignes; x++) {
            for (int y = 0; y < grille.nbColonnes; y++) {
				final int x1 = x;
				final int y1 = y;
                grille.grille[x][y] = new Case();
                // grille[x][y].setBorder(BorderFactory.createLineBorder(Color.GRAY));
				grille.grille[x][y].addMouseListener(new MouseAdapter() {
					@Override
					public void mouseClicked(MouseEvent e) {
						set(x1, y1, SwingUtilities.isRightMouseButton(e));
					}
				});
                grille.grille[x][y].setIcon(grille.icons.get(9)); 
				grille.grille[x][y].setValue("9");
            }
		}
	}

	public void set(int _i, int _j, boolean rightClickPressed) {
		this.i = _i;
		this.j = _j;
		this.rightClickPressed = rightClickPressed;
		setChanged();
		notifyObservers();
	}
}

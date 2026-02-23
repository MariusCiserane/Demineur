import java.awt.image.BufferedImage;
import java.io.File;
import java.util.HashMap;
import java.util.Observable;

import javax.imageio.ImageIO;
import javax.swing.ImageIcon;

public class Jeu extends Observable {
    public int nbLignes, nbColonnes;
    public int i, j;
	public boolean rightClickPressed;
    public Grille grille;
	public HashMap<Integer, ImageIcon> icons;

    public Jeu(int lignes, int colonnes, Grille.Type typeGrille) {
        this.nbLignes = lignes;
        this.nbColonnes = colonnes;
		this.icons = new HashMap<>();
        switch (typeGrille) {
            case CARREE:
                grille = new GrilleCarree(nbLignes, nbColonnes);
                break;

            case HEXAGONALE:
                grille = new GrilleHex(nbLignes, nbColonnes);
                break;
        
            default:
                assert true: "Type inconnu !";
                break;
        }
        chargerAssets();
    }

	private void chargerAssets() {
        try {
            BufferedImage spriteSheet = ImageIO.read(new File("ressources/assets.png"));
            int size = spriteSheet.getWidth() / 4 -1;

            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    // BufferedImage sub = spriteSheet.getSubimage(c * (size+1) + 1, r * (size+1) + 1, size, size);
                    BufferedImage sub = spriteSheet.getSubimage(c * (size+1), r * (size+1), size, size);
                    icons.put(r * 4 + c, new ImageIcon(sub));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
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

import java.awt.image.BufferedImage;
import java.io.File;
import java.util.HashMap;
import java.util.Observable;

import javax.imageio.ImageIO;
import javax.swing.ImageIcon;

public class Jeu extends Observable {
    public int nbLignes, nbColonnes;
    public int i, j;
	public boolean masquer;
	public HashMap<Integer, ImageIcon> icons;

    public Jeu(int lignes, int colonnes) {
        this.nbLignes = lignes;
        this.nbColonnes = colonnes;
		this.icons = new HashMap<>();
        chargerAssets();
    }

	private void chargerAssets() {
        try {
            BufferedImage spriteSheet = ImageIO.read(new File("assets.png"));
            int size = spriteSheet.getWidth() / 4;

            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    BufferedImage sub = spriteSheet.getSubimage(c * size, r * size, size, size);
                    icons.put(r * 4 + c, new ImageIcon(sub));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

	public void set(int _i, int _j, boolean masquer) {
		this.i = _i;
		this.j = _j;
		this.masquer = masquer;
		setChanged();
		notifyObservers();
	}
}

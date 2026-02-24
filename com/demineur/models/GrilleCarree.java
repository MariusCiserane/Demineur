import java.awt.image.BufferedImage;
import java.io.File;
import java.util.ArrayList;

import javax.imageio.ImageIO;
import javax.swing.ImageIcon;

public class GrilleCarree extends Grille {

	public GrilleCarree(int nbLignes, int nbColonnes) {
		super(nbLignes, nbColonnes);
	}

	public ArrayList<Case> getVoisins(Case c) {
		return null;
	}

	public void poseBombes() {

	}

	protected void chargerAssets() {
        try {
            BufferedImage spriteSheet = ImageIO.read(new File("ressources/assets.png"));
            int size = spriteSheet.getWidth() / 4 -1;

            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    BufferedImage sub = spriteSheet.getSubimage(c * (size+1), r * (size+1), size, size);
                    icons.put(r * 4 + c, new ImageIcon(sub));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}

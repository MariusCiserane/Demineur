import java.awt.Point;
import java.awt.image.BufferedImage;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;

import javax.imageio.ImageIO;
import javax.swing.ImageIcon;

public class GrilleCarree extends Grille {

	public GrilleCarree(int nbLignes, int nbColonnes) {
		super(nbLignes, nbColonnes);
	}

	public ArrayList<Case> getVoisins(Case c) {
		Point base = coordonnees.get(c);
		int x = base.x, y = base.y;
		ArrayList<Integer> X = new ArrayList<>(), Y = new ArrayList<>();
		ArrayList<Case> result = new ArrayList<>();
		if (x > 0 && x < nbLignes) X.add(x-1);
		if (x >= 0 && x < nbLignes-1) X.add(x+1);
		if (y > 0 && y < nbColonnes) Y.add(y-1);
		if (y >= 0 && y < nbColonnes-1) Y.add(y+1);
		X.add(x); Y.add(y);

		for (Integer line : X) {
			for (Integer col : Y) {
				result.add(cases[line][col]);
			}
		}

		result.remove(c);
		
		return result;
	}

	public void poseBombes() {

	}

	protected void chargerAssets() {
        try {
            BufferedImage spriteSheet = ImageIO.read(new File("ressources/assets.png"));
            int size = spriteSheet.getWidth() / 4 -1;

			Case.Asset[] assets = Case.Asset.values();

            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    BufferedImage sub = spriteSheet.getSubimage(c * (size+1), r * (size+1), size, size);
                    icons.put(assets[r * 4 + c], new ImageIcon(sub));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

	public Iterator<Case> iterator() {return null;}

}

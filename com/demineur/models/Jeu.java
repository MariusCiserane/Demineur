import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Observable;

import javax.imageio.ImageIO;

public class Jeu extends Observable {
    public int nbLignes, nbColonnes;
    public int i, j;
	public HashMap<Integer, BufferedImage> images;

    public Jeu(int lignes, int colonnes) {
        this.nbLignes = lignes;
        this.nbColonnes = colonnes;
		this.images = new HashMap<>();
        chargerAssets();
    }

	private void chargerAssets() {
        try {
            BufferedImage spriteSheet = ImageIO.read(new File("assets.png"));
            
            int largeurTile = spriteSheet.getWidth() / 4;
            int hauteurTile = spriteSheet.getHeight() / 4;

            for (int row = 0; row < 4; row++) {
                for (int col = 0; col < 4; col++) {
                    BufferedImage subImage = spriteSheet.getSubimage(
                        col * largeurTile, 
                        row * hauteurTile, 
                        largeurTile, 
                        hauteurTile
                    );
                    
                    images.put(row * 4 + col, subImage);
                }
            }
        } catch (IOException e) {
            System.err.println("Erreur : Impossible de charger assets.png");
            e.printStackTrace();
        }
    }

    public void set(int _i, int _j) {
        this.i = _i;
        this.j = _j;
        setChanged();
        notifyObservers();
    }
}
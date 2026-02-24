import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.Point;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.util.Observable;
import java.util.Observer;

// import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JFrame;

public class MF extends JFrame implements Observer {

	private Grille grille;
    private Jeu jeu;
	private int size = 600;

    MF(Jeu jeu) {
        this.jeu = jeu;
        this.grille = jeu.grille;

        this.setTitle("Démineur");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setMinimumSize(new Dimension(size, size));
		this.setLocationRelativeTo(null);

        this.setLayout(new GridLayout(grille.nbLignes, grille.nbColonnes));

        for (int x = 0; x < grille.nbLignes; x++) {
            for (int y = 0; y < grille.nbColonnes; y++) {    
                this.add(grille.cases[x][y]);
            }
        }
		
        this.pack();

		this.addComponentListener(new ComponentAdapter() {
			@Override
			public void componentResized(ComponentEvent e) {
				// int newHeight = getHeight();
				// int newWidth = getWidth();
				// size = (newHeight == size) ? newWidth:newHeight;
				// setSize(size, size);
				updateAffichage();
			}
		});

		updateAffichage();
    }

	@Override
	public void update(Observable o, Object arg) {
		Case caseTmp = this.grille.cases[jeu.i][jeu.j];
		Case.Asset newImage, name = caseTmp.getValue();

		switch (name) {
			case CASE_CACHEE:
				newImage = (jeu.rightClickPressed) ? Case.Asset.DRAPEAU:Case.Asset.BOMBE_ROUGE;
				break;
			case DRAPEAU:
				newImage = (jeu.rightClickPressed) ? Case.Asset.CASE_CACHEE:Case.Asset.DRAPEAU;
				break;
			default:
				newImage = name;
				break;
		}

		Image im = grille.icons.get(newImage).getImage();
		this.grille.cases[jeu.i][jeu.j].setIcon(new ImageIcon(im.getScaledInstance(caseTmp.getWidth(), caseTmp.getHeight(), Image.SCALE_SMOOTH)));
		this.grille.cases[jeu.i][jeu.j].setValue(newImage);
		
		// Case newCase = grille.cases[jeu.i][jeu.j];
		// Point loc = grille.coordonnees.get(newCase);
		
		// System.out.println("Case : " + (loc.toString()) + " ; val : " + newCase.getValue());
		// for (Case case1 : grille.getVoisins(newCase)) {
		// 	System.out.println("val : " + case1.getValue());
		// }
	}

	public void updateAffichage() {
		int h = this.grille.cases[0][0].getHeight();
        int w = this.grille.cases[0][0].getWidth();
		for (int x = 0; x < grille.nbLignes; x++) {
            for (int y = 0; y < grille.nbColonnes; y++) { 
				Case.Asset key = grille.cases[x][y].getValue();
				Image im = grille.icons.get(key).getImage();
                this.grille.cases[x][y].setIcon(new ImageIcon(im.getScaledInstance(w, h, Image.SCALE_SMOOTH)));
            }
        }
	}
}

import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.Observable;
import java.util.Observer;

// import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.SwingUtilities;

public class MF extends JFrame implements Observer {

	private Grille plateau;
    private Jeu jeu;
	private int size = 600;

    MF(Jeu jeu) {
        this.jeu = jeu;
        this.plateau = jeu.grille;

        this.setTitle("Démineur");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setMinimumSize(new Dimension(size, size));
		this.setLocationRelativeTo(null);

        this.setLayout(new GridLayout(plateau.nbLignes, plateau.nbColonnes));

        for (int x = 0; x < plateau.nbLignes; x++) {
            for (int y = 0; y < plateau.nbColonnes; y++) {
				final int x1 = x;
				final int y1 = y;
                plateau.grille[x][y] = new JLabel();
                // grille[x][y].setBorder(BorderFactory.createLineBorder(Color.GRAY));
				plateau.grille[x][y].addMouseListener(new MouseAdapter() {
					@Override
					public void mouseClicked(MouseEvent e) {
						jeu.set(x1, y1, SwingUtilities.isRightMouseButton(e));
					}
				});
                plateau.grille[x][y].setIcon(jeu.icons.get(9)); 
				plateau.grille[x][y].setName("9");
                
                this.add(plateau.grille[x][y]);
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
		int indexImage;
		String name = this.plateau.grille[jeu.i][jeu.j].getName();
		switch (name) {
			case "9":
				indexImage = (jeu.rightClickPressed) ? 10:15;
				break;
			case "10":
				indexImage = (jeu.rightClickPressed) ? 9:10;
				break;
			default:
				indexImage = Integer.parseInt(name);
				break;
		}

        int h = this.plateau.grille[jeu.i][jeu.j].getHeight();
        int w = this.plateau.grille[jeu.i][jeu.j].getWidth();
		Image im = jeu.icons.get(indexImage).getImage();
		this.plateau.grille[jeu.i][jeu.j].setIcon(new ImageIcon(im.getScaledInstance(w, h, Image.SCALE_SMOOTH)));
		this.plateau.grille[jeu.i][jeu.j].setName(Integer.toString(indexImage));
	}

	public void updateAffichage() {
		int h = this.plateau.grille[0][0].getHeight();
        int w = this.plateau.grille[0][0].getWidth();
		for (int x = 0; x < plateau.nbLignes; x++) {
            for (int y = 0; y < plateau.nbColonnes; y++) { 
				Integer key = Integer.parseInt(plateau.grille[x][y].getName());
				Image im = jeu.icons.get(key).getImage();
                this.plateau.grille[x][y].setIcon(new ImageIcon(im.getScaledInstance(w, h, Image.SCALE_SMOOTH)));
            }
        }
	}
}

import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.Observable;
import java.util.Observer;

import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.SwingUtilities;

public class MF extends JFrame implements Observer {

	private JLabel[][] grille;
    private Jeu jeu;

    MF(Jeu jeu) {
        this.jeu = jeu;
        this.grille = new JLabel[jeu.nbLignes][jeu.nbColonnes];

        this.setTitle("Démineur");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setMinimumSize(new Dimension(400, 400));
		this.setLocationRelativeTo(null);

        this.setLayout(new GridLayout(jeu.nbLignes, jeu.nbColonnes));

        for (int x = 0; x < jeu.nbLignes; x++) {
            for (int y = 0; y < jeu.nbColonnes; y++) {
				final int x1 = x;
				final int y1 = y;
                grille[x][y] = new JLabel();
                grille[x][y].setBorder(BorderFactory.createLineBorder(Color.GRAY));
				grille[x][y].addMouseListener(new MouseAdapter() {
					@Override
					public void mouseClicked(MouseEvent e) {
						jeu.set(x1, y1, SwingUtilities.isRightMouseButton(e));
					}
				});
                grille[x][y].setIcon(jeu.icons.get(9)); 
                
                this.add(grille[x][y]);
            }
        }
        this.pack();
    }

	@Override
	public void update(Observable o, Object arg) {
		int indexImage = 15; 
        this.grille[jeu.i][jeu.j].setIcon(jeu.icons.get(indexImage));
	}
}

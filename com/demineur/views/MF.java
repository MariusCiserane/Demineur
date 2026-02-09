import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.Observable;
import java.util.Observer;

import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

public class MF extends JFrame implements Observer {

	private JPanel[][] tab;
	private Jeu jeu;

	public MF(Jeu jeu) {
		this.jeu = jeu;
		this.tab = new JPanel[jeu.nbLignes][jeu.nbColonnes];

		// Configuration de la fenêtre
        this.setTitle("Démineur");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setMinimumSize(new Dimension(400, 400));
		this.setLocationRelativeTo(null);

		// On utilise un GridLayout pour organiser les cases
        this.setLayout(new GridLayout(jeu.nbLignes, jeu.nbColonnes));

		for (int i = 0; i < jeu.nbLignes; i++) {
			for (int j = 0; j < jeu.nbColonnes; j++) {

				final int x = i;
				final int y = j;

				this.tab[i][j] = new JPanel();
				tab[i][j].setBorder(BorderFactory.createLineBorder(Color.GRAY));
				tab[i][j].addMouseListener(new MouseAdapter() {
					@Override
					public void mouseClicked(MouseEvent e) {
						jeu.set(x, y, SwingUtilities.isRightMouseButton(e));
					}
				});
				this.add(tab[i][j]);
			}
		}

		this.pack(); // Ajuste la taille de la fenêtre au contenu
	}

	@Override
	public void update(Observable o, Object arg) {
		if()
		this.tab[jeu.i][jeu.j].setBackground(Color.RED); // On change l'apparence
		this.tab[jeu.i][jeu.j].revalidate();             // On vérifie la structure (sécurité)
		this.tab[jeu.i][jeu.j].repaint();                // On force le rafraîchissement visuel
	}
}

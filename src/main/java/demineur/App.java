package demineur;

import javax.swing.SwingUtilities;

import demineur.controllers.Jeu;
import demineur.controllers.Jeu.Difficulté;
import demineur.models.Grille.Type;
import demineur.views.MF;

public class App {
	public static void main(String[] args) {
		SwingUtilities.invokeLater(
			new Runnable() {
				public void run() {
					var jeu = new Jeu(Type.CARREE, Difficulté.FACILE);
					var myFrame = new MF(jeu);
					jeu.onClickObserver(myFrame.grilleView);
				}
			}
		);
	}
}

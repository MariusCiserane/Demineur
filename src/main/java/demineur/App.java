package demineur;

import javax.swing.SwingUtilities;

import demineur.models.*;
import demineur.views.MF;

public class App {
	public static void main(String[] args) {
		SwingUtilities.invokeLater(
			new Runnable() {
				public void run() {
					var jeu = new Jeu(6, Grille.Type.HEXAGONALE, 0.4f);
					var myFrame = new MF(jeu);
					jeu.onClickObserver(myFrame.grilleView);
				}
			}
		);
	}
}

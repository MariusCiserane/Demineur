package com.demineur;

import javax.swing.SwingUtilities;

import com.demineur.models.*;
import com.demineur.views.MF;

public class App {
	public static void main(String[] args) {
		SwingUtilities.invokeLater(
			new Runnable() {
				public void run() {
					var jeu = new Jeu();
					var myFrame = new MF(jeu);
					jeu.onClickObserver(myFrame.grilleView);
				}
			}
		);
	}
}

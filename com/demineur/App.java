package com.demineur;

import java.util.Observer;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;

import com.demineur.models.*;
import com.demineur.views.MF;

public class App {
	public static void main(String[] args) {
		var jeu = new Jeu(10, 20, Grille.Type.CARREE);
		var myFrame = new MF(jeu);
		jeu.onClickObserver(myFrame.grilleView);
		//jeu.addObserver((Observer)myFrame);

		SwingUtilities.invokeLater(
			new Runnable() {
				public void run() {
					myFrame.setVisible(true);
				}
			}
		);
	}
}

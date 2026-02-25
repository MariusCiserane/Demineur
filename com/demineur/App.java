package com.demineur;

import java.util.Observer;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;

import com.demineur.models.*;
import com.demineur.views.MF;

public class App {
	public static void main(String[] args) {
		SwingUtilities.invokeLater(
			new Runnable() {
				public void run() {
					var jeu = new Jeu(20, 10, Grille.Type.CARREE);
					var myFrame = new MF(jeu);
					jeu.onClickObserver(myFrame.grilleView);
				}
			}
		);
	}
}

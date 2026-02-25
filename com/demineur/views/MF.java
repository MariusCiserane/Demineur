package com.demineur.views;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Image;
import java.awt.Point;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.util.Observable;
import java.util.Observer;

// import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JFrame;

import com.demineur.models.*;

public class MF extends JFrame {

	private Jeu jeu;
	private int size = 600;
	public GrilleView grilleView;

	public MF(Jeu jeu) {
		this.jeu = jeu;

		this.setTitle("Démineur");
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setMinimumSize(new Dimension(size, size));
		this.setLocationRelativeTo(null);
		this.setLayout(null);

		switch( jeu.grille.getType() ) {
			case CARREE    : this.grilleView = new GrilleCarreeView(jeu.grille); break;
			case HEXAGONALE: this.grilleView = new GrilleHexView(jeu.grille)   ; break;
		}
		this.add(this.grilleView);
		this.setVisible(true);
		this.grilleView.center();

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

		this.setBackground(Color.red);
	}

	public void updateAffichage() {
		// int h = this.grille.cases[0][0].getHeight();
		// int w = this.grille.cases[0][0].getWidth();
		// for (int x = 0; x < grille.nbLignes; x++) {
		// 	for (int y = 0; y < grille.nbColonnes; y++) { 
		// 		Case.Asset key = grille.cases[x][y].getValue();
		// 		Image im = grille.icons.get(key).getImage();
		// 		this.grille.cases[x][y].setIcon(new ImageIcon(im.getScaledInstance(w, h, Image.SCALE_SMOOTH)));
		// 	}
		// }
	}
}

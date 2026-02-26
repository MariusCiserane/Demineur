package demineur.views;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;

import java.awt.BorderLayout;
import javax.swing.JFrame;

import demineur.models.*;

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
		this.setLayout(new BorderLayout());

		switch( jeu.grille.getType() ) {
			case CARREE    : this.grilleView = new GrilleCarreeView(jeu.grille); break;
			case HEXAGONALE: this.grilleView = new GrilleHexView(jeu.grille)   ; break;
		}
		this.add(this.grilleView, BorderLayout.CENTER);
		this.setVisible(true);
		this.grilleView.center();

		this.setBackground(Color.red);
	}
}

package com.demineur.models;

import javax.swing.JLabel;

public class Case extends JLabel {

	public enum Asset {
		N1, N2, N3, N4, 
		N5, N6, N7, N8, 
		CASE_VIDE, CASE_CACHEE, DRAPEAU, BOMBE_BARRÉE, 
		INTERROGATION_VISIBLE, INTERROGATION_NON_VISIBLE, BOMBE_VISIBLE, BOMBE_ROUGE
	}

	private Asset value;
	public int nbBombes = 0;

	public void setValue(Asset val) {value = val;}

	public Asset getValue() {return value;}

}

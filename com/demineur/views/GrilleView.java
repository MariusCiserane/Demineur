package com.demineur.views;

import java.util.HashMap;

import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import javax.swing.JPanel;

import com.demineur.models.Grille;
import com.demineur.models.Case;



abstract class GrilleView extends JPanel
{
	record ClickEvent(int x, int y, boolean isRightClick) {}

	protected Grille grille;
	protected HashMap<Case.Value, BufferedImage> value2img;
	protected HashMap<Case.Cover, BufferedImage> cover2img;

	public GrilleView(Grille grille) {
		this.grille = grille;
		this.value2img = new HashMap<>();
		this.cover2img = new HashMap<>();
	}

	public abstract ClickEvent resolveClick(MouseEvent e);
}

package com.demineur.views;

import java.awt.GridLayout;
import java.awt.event.MouseEvent;
import javax.swing.JPanel;

import com.demineur.models.Grille;
import com.demineur.models.Case;



public class GrilleHexView extends GrilleView
{
	public GrilleHexView(Grille grille)
	{
		super(grille);

	}

	@Override
	public void center() { return; }

	@Override
	public Case resolveClick(int og_x, int og_y)
	{
		return null;
	}
}

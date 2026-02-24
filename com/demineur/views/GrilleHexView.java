package com.demineur.views;

import java.awt.GridLayout;
import java.awt.event.MouseEvent;
import javax.swing.JPanel;

import com.demineur.models.Grille;



public class GrilleHexView extends GrilleView
{
	public GrilleHexView(Grille grille)
	{
		super(grille);

	}

	@Override
	public ClickEvent resolveClick(MouseEvent e)
	{
		return null;
	}
}

package demineur.views;

import demineur.models.Grille;
import demineur.models.Case;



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

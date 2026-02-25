package com.demineur.views;

import java.io.File;

import java.awt.Graphics;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import javax.swing.JPanel;
import javax.swing.ImageIcon;
import javax.swing.SwingUtilities;

import com.demineur.models.Grille;
import com.demineur.models.Case;



public class GrilleCarreeView extends GrilleView
{
	private float ogCellSize = 50;


	public GrilleCarreeView(Grille grille)
	{
		super(grille);

	 	try {
	 		BufferedImage spriteSheet = ImageIO.read(new File("ressources/assets.png"));
	 		int size = spriteSheet.getWidth() / 4;

			this.value2img.put(Case.Value.N1          , spriteSheet.getSubimage(0*size, 0*size, size, size));
			this.value2img.put(Case.Value.N2          , spriteSheet.getSubimage(1*size, 0*size, size, size));
			this.value2img.put(Case.Value.N3          , spriteSheet.getSubimage(2*size, 0*size, size, size));
			this.value2img.put(Case.Value.N4          , spriteSheet.getSubimage(3*size, 0*size, size, size));
			this.value2img.put(Case.Value.N5          , spriteSheet.getSubimage(0*size, 1*size, size, size));
			this.value2img.put(Case.Value.N6          , spriteSheet.getSubimage(1*size, 1*size, size, size));
			this.value2img.put(Case.Value.N7          , spriteSheet.getSubimage(2*size, 1*size, size, size));
			this.value2img.put(Case.Value.N8          , spriteSheet.getSubimage(3*size, 1*size, size, size));
			this.value2img.put(Case.Value.VIDE        , spriteSheet.getSubimage(0*size, 2*size, size, size));
			this.value2img.put(Case.Value.BOMB        , spriteSheet.getSubimage(2*size, 3*size, size, size));
			this.value2img.put(Case.Value.CROSSED_BOMB, spriteSheet.getSubimage(3*size, 2*size, size, size));
			this.value2img.put(Case.Value.RED_BOMB    , spriteSheet.getSubimage(3*size, 3*size, size, size));
			this.value2img.put(Case.Value.QUESTION    , spriteSheet.getSubimage(0*size, 3*size, size, size));

			this.cover2img.put(Case.Cover.BASIC   , spriteSheet.getSubimage(1*size, 2*size, size, size));
			this.cover2img.put(Case.Cover.FLAG    , spriteSheet.getSubimage(2*size, 2*size, size, size));
			this.cover2img.put(Case.Cover.QUESTION, spriteSheet.getSubimage(1*size, 3*size, size, size));
	 	}
		catch (Exception e) {
	 		e.printStackTrace();
	 	}
	}

	@Override
	public void center()
	{
		var winSize = this.getParent().getSize();
		var grSize = this.grille.getSize();

		if( (float)grSize.width / (float)grSize.height < (float)winSize.width / (float)winSize.height )
		{
			this.ogCellSize = (float)winSize.height / (float) grSize.height;
			float occupationPercent = (float)grSize.width * ogCellSize / (float)winSize.width;
			this.setBounds(
				  (int)((float)winSize.height * (1f - occupationPercent) / 2)
				, 0
				, (int)((float)grSize.width * ogCellSize)
				, winSize.height
			);
		}
		else
		{
			this.ogCellSize = (float)winSize.width / (float) grSize.width;
			float occupationPercent = (float)grSize.height * ogCellSize / (float)winSize.height;
			this.setBounds(
				  0
				, (int)((float)winSize.width * (1f - occupationPercent) / 2)
				, winSize.width
				, (int)((float)grSize.height * ogCellSize)
			);
		}

	}
	@Override
	public void setBounds(int x, int y, int w, int h) { super.setBounds(x, y, w, h); System.out.println("%d, %d, %d, %d".formatted(x, y, w, h)); }

	@Override
	public Case resolveClick(int og_x, int og_y)
	{
		int x = og_x / (int)ogCellSize, y = og_y / (int)ogCellSize;
		if( 0 <= x && x < this.grille.nbColonnes && 0 <= y && y < this.grille.nbLignes )
			return this.grille.cases[y][x];
		else return null;
	}

	@Override
	public void paintComponent(Graphics g)
	{
		for(int y=0; y < this.grille.nbLignes; y++) {
			for(int x=0; x < this.grille.nbColonnes; x++)
			{
				Case c = this.grille.cases[y][x];
				BufferedImage img = (c.getCover() == null) ? this.value2img.get(c.getValue()) : this.cover2img.get(c.getCover());
				g.drawImage(img, (int)ogCellSize*x, (int)ogCellSize*y, (int)ogCellSize, (int)ogCellSize, null);
			}
		}
	}
}

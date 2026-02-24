package com.demineur.views;

import java.io.File;

import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.imageio.ImageIO;
import javax.swing.JPanel;
import javax.swing.ImageIcon;
import javax.swing.SwingUtilities;

import com.demineur.models.Grille;
import com.demineur.models.Case;



public class GrilleCarreeView extends GrilleView
{
	private int pixelSize = 100;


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

		this.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e)
			{
				if( e.getID() != MouseEvent.MOUSE_CLICKED )
					return;

				boolean isRightClick;
				if( e.getButton() == MouseEvent.BUTTON3 )
					isRightClick = true;
				else if( e.getButton() == MouseEvent.BUTTON1 && (e.getModifiersEx() & MouseEvent.CTRL_DOWN_MASK)!=0 )
					isRightClick = true;
				else if( e.getButton() == MouseEvent.BUTTON1 )
					isRightClick = false;
				else return;

				int x = e.getX() / pixelSize, y = e.getY() / pixelSize;

			}
		});
	}

	@Override
	public ClickEvent resolveClick(MouseEvent e)
	{
		return null;
	}

	@Override
	public void paintComponent(Graphics g)
	{
		for(int y=0; y < this.grille.nbLignes; y++) {
			for(int x=0; x < this.grille.nbColonnes; x++)
			{
				Case c = this.grille.cases[y][x];
				BufferedImage img = (c.cover == null) ? this.value2img.get(c.value) : this.cover2img.get(c.cover);
				g.drawImage(img, pixelSize*x, pixelSize*y, pixelSize, pixelSize, null);
			}
		}
	}
}

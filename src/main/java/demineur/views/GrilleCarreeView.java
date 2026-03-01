package demineur.views;

import java.io.File;

import java.awt.Graphics;
import java.awt.Rectangle;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseWheelEvent;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;

import demineur.models.Grille;
import demineur.models.Case;
import java.awt.Color;



public class GrilleCarreeView extends GrilleView
{
	private float cellSize = 50;
	private Rectangle display;


	public GrilleCarreeView(Grille grille)
	{
		super(grille);

		this.display = new Rectangle();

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

		this.addMouseWheelListener(new MouseAdapter() {
			@Override
			public void mouseWheelMoved(MouseWheelEvent e)
			{
				double precise = e.getPreciseWheelRotation();
				if( e.isShiftDown() )
					GrilleCarreeView.this.display.x -= (int)(precise * 5);
				else GrilleCarreeView.this.display.y -= (int)(precise * 5);
				GrilleCarreeView.this.repaint();
			}
		});
	}

	@Override
	public void center()
	{
		var winSize = this.getSize();
		var grSize = this.grille.getSize();

		if( (float)grSize.width / (float)grSize.height < (float)winSize.width / (float)winSize.height )
		{
			this.cellSize = (float)winSize.height / (float) grSize.height;
			float occupationPercent = (float)grSize.width * cellSize / (float)winSize.width;
			this.display.setBounds(
				  -(int)((float)winSize.height * occupationPercent / 2)
				, -winSize.height / 2
				, (int)((float)grSize.width * cellSize)
				, winSize.height
			);
		}
		else
		{
			this.cellSize = (float)winSize.width / (float) grSize.width;
			float occupationPercent = (float)grSize.height * cellSize / (float)winSize.height;
			this.display.setBounds(
				  -winSize.width / 2
				, -(int)((float)winSize.width * occupationPercent / 2)
				, winSize.width
				, (int)((float)grSize.height * cellSize)
			);
		}

	}
	
	@Override
	public Case resolveClick(int og_x, int og_y)
	{
		int x = (og_x - this.display.x - this.getSize().width /2) / (int)cellSize
		  , y = (og_y - this.display.y - this.getSize().height/2) / (int)cellSize;
		if( 0 <= x && x < this.grille.nbColonnes && 0 <= y && y < this.grille.nbLignes )
			return this.grille.cases[y][x];
		else return null;
	}

	@Override
	public void paintComponent(Graphics g)
	{
		setBackground(Color.blue);

		int centerx = this.getSize().width  / 2
		  , centery = this.getSize().height / 2;

		for(int y=0; y < this.grille.nbLignes; y++) {
			for(int x=0; x < this.grille.nbColonnes; x++)
			{
				Case c = this.grille.cases[y][x];
				BufferedImage img = (c.estVisible()) ? this.value2img.get(c.getValue()) : this.cover2img.get(c.getCover());
				g.drawImage(img
					, centerx + this.display.x + (int)this.cellSize*x
					, centery + this.display.y + (int)this.cellSize*y
					, (int)this.cellSize
					, (int)this.cellSize
				, null);
			}
		}
	}
}

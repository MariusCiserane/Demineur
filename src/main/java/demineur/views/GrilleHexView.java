package demineur.views;

import java.io.File;
import java.util.HashMap;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;

import demineur.models.Grille;
import demineur.models.Case;



public class GrilleHexView extends GrilleView
{
	private float cellSize = 50;
	protected HashMap<Case.Value, Color> value2color;
	protected HashMap<Case.Cover, Color> cover2color;


	public GrilleHexView(Grille grille)
	{
		super(grille);

	 	try {
			this.value2color = new HashMap<>();
			this.cover2color = new HashMap<>();

	 		BufferedImage spriteSheet = ImageIO.read(new File("ressources/assets.png"));
	 		int size = spriteSheet.getWidth() / 4;

			Color baseFillColor     = new Color(spriteSheet.getRGB(0*size +2, 1*size +2))
			    , gameoverFillColor = new Color(spriteSheet.getRGB(3*size +2, 3*size +2));

			this.value2img.put(Case.Value.N1          , spriteSheet.getSubimage(0*size +2, 0*size +2, size -4, size -4)); this.value2color.put(Case.Value.N1          ,     baseFillColor);
			this.value2img.put(Case.Value.N2          , spriteSheet.getSubimage(1*size +2, 0*size +2, size -4, size -4)); this.value2color.put(Case.Value.N2          ,     baseFillColor);
			this.value2img.put(Case.Value.N3          , spriteSheet.getSubimage(2*size +2, 0*size +2, size -4, size -4)); this.value2color.put(Case.Value.N3          ,     baseFillColor);
			this.value2img.put(Case.Value.N4          , spriteSheet.getSubimage(3*size +2, 0*size +2, size -4, size -4)); this.value2color.put(Case.Value.N4          ,     baseFillColor);
			this.value2img.put(Case.Value.N5          , spriteSheet.getSubimage(0*size +2, 1*size +2, size -4, size -4)); this.value2color.put(Case.Value.N5          ,     baseFillColor);
			this.value2img.put(Case.Value.N6          , spriteSheet.getSubimage(1*size +2, 1*size +2, size -4, size -4)); this.value2color.put(Case.Value.N6          ,     baseFillColor);
			this.value2img.put(Case.Value.N7          , spriteSheet.getSubimage(2*size +2, 1*size +2, size -4, size -4)); this.value2color.put(Case.Value.N7          ,     baseFillColor);
			this.value2img.put(Case.Value.N8          , spriteSheet.getSubimage(3*size +2, 1*size +2, size -4, size -4)); this.value2color.put(Case.Value.N8          ,     baseFillColor);
			this.value2img.put(Case.Value.VIDE        , spriteSheet.getSubimage(0*size +2, 2*size +2, size -4, size -4)); this.value2color.put(Case.Value.VIDE        ,     baseFillColor);
			this.value2img.put(Case.Value.BOMB        , spriteSheet.getSubimage(2*size +2, 3*size +2, size -4, size -4)); this.value2color.put(Case.Value.BOMB        ,     baseFillColor);
			this.value2img.put(Case.Value.CROSSED_BOMB, spriteSheet.getSubimage(3*size +2, 2*size +2, size -4, size -4)); this.value2color.put(Case.Value.CROSSED_BOMB,     baseFillColor);
			this.value2img.put(Case.Value.RED_BOMB    , spriteSheet.getSubimage(3*size +2, 3*size +2, size -4, size -4)); this.value2color.put(Case.Value.RED_BOMB    , gameoverFillColor);
			this.value2img.put(Case.Value.QUESTION    , spriteSheet.getSubimage(0*size +2, 3*size +2, size -4, size -4)); this.value2color.put(Case.Value.QUESTION    ,     baseFillColor);

			this.cover2img.put(Case.Cover.BASIC   , spriteSheet.getSubimage(1*size +2, 2*size +2, size -4, size -4)); this.cover2color.put(Case.Cover.BASIC   , baseFillColor);
			this.cover2img.put(Case.Cover.FLAG    , spriteSheet.getSubimage(2*size +2, 2*size +2, size -4, size -4)); this.cover2color.put(Case.Cover.FLAG    , baseFillColor);
			this.cover2img.put(Case.Cover.QUESTION, spriteSheet.getSubimage(1*size +2, 3*size +2, size -4, size -4)); this.cover2color.put(Case.Cover.QUESTION, baseFillColor);
	 	}
		catch (Exception e) {
	 		e.printStackTrace();
	 	}
	}

	@Override
	public void center() // TODO
	{
		var winSize = this.getSize();
		var grSize = this.grille.getSize();

		if( (float)grSize.width / (float)grSize.height < (float)winSize.width / (float)winSize.height )
		{
			this.cellSize = (float)winSize.height / (float)grSize.height;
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
			this.cellSize = (float)winSize.width / (float)grSize.width;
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
		int centerx = this.getSize().width  / 2
		  , centery = this.getSize().height / 2;
		float zoom = (float)Math.pow(2, this.zoom_factor);

		int offsetx = centerx + (int)(zoom * (float)this.display.x)
		  , offsety = centery + (int)(zoom * (float)this.display.y);
		int width  = (int)(zoom * this.cellSize);
		int height = (int)(zoom * this.cellSize * Math.sqrt(3) / 2);
		int radius = (int)(zoom * this.cellSize / Math.sqrt(3));

		og_x -= offsetx;
		og_y -= offsety;

		int calc_y = Math.abs((og_x % width) - width/2) / (int)Math.sqrt(3);
		boolean reduce = (((og_y / height) % 2 == 0) ? calc_y : radius/2 - calc_y) > og_y % height;
		int y = og_y / height - (reduce ? 1 : 0);
		int x = (y % 2 == 0) ? og_x / width : (og_x - width/2) / width;
		System.out.println("x: %d, y: %d".formatted(x, y));

		if( 0 <= x && x < this.grille.nbColonnes && 0 <= y && y < this.grille.nbLignes )
			return this.grille.cases[y][x];
		else return null;
	}


	protected void paintComponent2D(Graphics2D g)
	{
		int centerx = this.getSize().width  / 2
		  , centery = this.getSize().height / 2;
		float zoom = (float)Math.pow(2, this.zoom_factor);

		int offsetx = centerx + (int)(zoom * (float)this.display.x)
		  , offsety = centery + (int)(zoom * (float)this.display.y);
		int width  = (int)(zoom * this.cellSize);
		int height = (int)(zoom * this.cellSize * Math.sqrt(3) / 2);
		int radius = (int)(zoom * this.cellSize / Math.sqrt(3));
		int imgs   = (int)((Math.sqrt(3) - 1) * (zoom * this.cellSize));

		int stroke = 2 * imgs / 20;
		int in_x = (int)((float)(2 * imgs / 48) * Math.sqrt(3) / 2);
		int in_y = (int)((float)(2 * imgs / 48) / 2);

		for(int y=0; y < this.grille.nbLignes; y++) {
			int off = ((y & 1) == 0) ? width/2 : width;
			for(int x=0; x < this.grille.nbColonnes; x++)
			{
				Case c = this.grille.cases[y][x];
				if( c == null ) continue;
				BufferedImage img = (c.estVisible()) ? this.value2img.get(c.getValue())   : this.cover2img.get(c.getCover()  );
				Color fillColor   = (c.estVisible()) ? this.value2color.get(c.getValue()) : this.cover2color.get(c.getCover());

				int basex = offsetx + width *x;
				int basey = offsety + height*y;

				// UP -> UP-LEFT -> DOWN-LEFT -> DOWN -> DOWN-RIGHT -> UP-RIGHT
				int[] coordsx = {basex + off     , basex + off - width/2 +in_x, basex + off - width/2 +in_x, basex + off               , basex + off + width/2 -in_x, basex + off + width/2 -in_x};
				int[] coordsy = {basey + stroke/2, basey      + radius/2 +in_y, basey       + height  -in_y, basey + 2*radius -stroke/2, basey       + height  -in_y, basey      + radius/2 +in_y};
				
				g.setColor(fillColor);
				g.fillPolygon(coordsx, coordsy, 6);

				g.drawImage(img
					, basex + off    - imgs/2
					, basey + radius - imgs/2
					, imgs
					, imgs
				, null);

				g.setColor((c.estVisible()) ? new Color(40,40,40) : new Color(120, 120, 120));
				g.setStroke(new BasicStroke(stroke));
				g.drawPolygon(coordsx, coordsy, 6);
			}
		}
	}


	@Override
	public void paintComponent(Graphics g)
	{
		g.setColor(Color.blue);
		g.fillRect(0, 0, getWidth(), getHeight());

		switch( g ) {
			case Graphics2D g2D : this.paintComponent2D(g2D); break;
			default : return;
		}
	}
}

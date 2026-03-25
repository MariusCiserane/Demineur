package demineur.views;

import java.util.HashMap;
import java.util.Observable;
import java.util.Observer;

import java.awt.Rectangle;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseWheelEvent;
import java.awt.image.BufferedImage;
import javax.swing.JPanel;

import demineur.models.Grille;
import demineur.models.Case;



@SuppressWarnings("deprecation")
public abstract class GrilleView extends JPanel implements Observer
{
	protected Grille grille;
	protected HashMap<Case.Value, BufferedImage> value2img;
	protected HashMap<Case.Cover, BufferedImage> cover2img;
	protected Rectangle display;
	protected double zoom_factor;

	public GrilleView(Grille grille) {
		this.grille = grille;
		this.value2img = new HashMap<>();
		this.cover2img = new HashMap<>();
		this.display = new Rectangle();
		this.zoom_factor = 0D;

		grille.addObserver(this);

		this.addMouseWheelListener(new MouseAdapter() {
			@Override
			public void mouseWheelMoved(MouseWheelEvent e)
			{
				double precise = e.getPreciseWheelRotation();
				if( (e.getModifiersEx() & MouseWheelEvent.CTRL_DOWN_MASK)!=0 )
				{
					GrilleView.this.zoom_factor += precise / 8D;
				} else {
					if( e.isShiftDown() )
						GrilleView.this.display.x -= (int)(precise * 5);
					else GrilleView.this.display.y -= (int)(precise * 5);
				}
				GrilleView.this.repaint();
			}
		});
	}

	public abstract void center();

	public abstract Case resolveClick(int og_x, int og_y);

	public void update(Observable o, Object arg) {
		this.repaint();
	}
}

import java.awt.Color;
import java.util.Observable;
import java.util.Observer;
import javax.swing.JFrame;
import javax.swing.JPanel;

public class MF extends JFrame implements Observer {

	private JPanel[][] tab;
	private Jeu jeu;

	MF(Jeu jeu) {
		this.jeu = jeu;
		this.tab = new JPanel[jeu.i][jeu.j];
	}

	@Override
	public void update(Observable o, Object arg) {
		this.tab[jeu.i][jeu.j].setBackground(Color.RED);
	}
}

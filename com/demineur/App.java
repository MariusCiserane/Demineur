import java.util.Observer;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;

public class App {
	public static void main(String[] args) {
		Jeu jeu = new Jeu();
		// jeu.set(10, 10);
		JFrame myFrame = new MF(jeu);
		jeu.addObserver((Observer)myFrame);

		SwingUtilities.invokeLater(
			new Runnable() {
				public void run() {
					myFrame.setVisible(true);
				}
			}
		);
	}
}

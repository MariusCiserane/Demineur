import javax.swing.JFrame;
import javax.swing.SwingUtilities;

public class Main {
	public static void main(String[] args) {
		Jeu j = new Jeu();
		JFrame mf = new MF(j);
		j.addObserver(mf);

		SwingUtilities.invokeLater(
			new Runnable() {
				public void run() {
					mf.setVisible(true);
				}
			}
		);
	}
}

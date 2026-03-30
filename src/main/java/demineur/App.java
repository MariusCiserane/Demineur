package demineur;

import javax.swing.SwingUtilities;

import demineur.controllers.Jeu;
import demineur.controllers.Jeu.Difficulté;
import demineur.models.Grille.Type;
import demineur.views.MF;

public class App {
	public static void main(String[] args) {
		if( args.length != 3 ) { help("nombre d'arguments"); return; }

		Type type;
		switch( args[0] ) {
			case "carre" : type = Type.CARREE    ; break;
			case "hex"   : type = Type.HEXAGONALE; break;
			default : help("type de grille"); return;
		}

		Difficulté difficulté;
		switch( args[1] ) {
			case "facile"    : difficulté = Difficulté.FACILE   ; break;
			case "moyen"     : difficulté = Difficulté.MOYENNE  ; break;
			case "difficile" : difficulté = Difficulté.DIFFICILE; break;
			default : help("difficulté"); return;
		}

		Integer coté = Integer.parseInt(args[2]);
		if( coté == null ) { help("taille"); return; }

		SwingUtilities.invokeLater(
			new Runnable() {
				public void run() {
					var jeu = new Jeu(coté, type, difficulté);
					var myFrame = new MF(jeu);
					jeu.onClickObserver(myFrame.grilleView);
				}
			}
		);
	}
	public static void help(String message) {
		System.out.println("%c[1;91mError%c[0;1m: %s%c[0m".formatted(0x1b, 0x1b, message, 0x1b));
		System.out.println("[demineur.exe] [type :carre|hex] [difficulte :facile|moyen|difficile] [taille :int]");
	}
}

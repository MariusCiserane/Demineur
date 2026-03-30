package demineur.models;

import demineur.models.Case.Cover;
import demineur.models.Case.Value;

public class IA {

	public static int triche = 0;
	public static int appel = 0;

	public static boolean jouerCoup(Grille grille) {
		appel++;
		var tmp = grille.getCasesVides().stream().filter(c -> c.getValue() != Value.BOMB).toList();
		if (tmp.isEmpty()) System.out.println("Problème !");
		Case cDefault = (tmp.isEmpty()) ? null:tmp.getFirst();
		for (var c : grille.bordure) {
			var voisins = grille.getVoisinsNonDecouverts(c);
			cDefault = voisins.get("noflags").getFirst();
			if (voisins.get("flags").size() == c.getNbBombes()) {
				grille.propagation(cDefault);
				return true;
			}
			else if (voisins.get("noflags").size()+voisins.get("flags").size() == c.getNbBombes()) {
				cDefault.setCover(Cover.FLAG);
				grille.nbDrapeaux++;
				grille.majBordureSuppr(cDefault);
				return true;
			}
		}
		if (cDefault.getValue() == Value.BOMB) {
			cDefault.setCover(Cover.FLAG);
			grille.nbDrapeaux++;
			grille.majBordureSuppr(cDefault);
		}
		else grille.propagation(cDefault);
		triche++;
		return false;
	}
}

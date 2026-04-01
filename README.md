# Projet Démineur - Polytech Lyon

![Language](https://img.shields.io/badge/Java-21+-blue.svg)
![Build](https://img.shields.io/badge/Build-Maven-orange)
![License](https://img.shields.io/badge/License-MIT-lightgrey)

Ce projet est une implémentation du jeu du Démineur développée en Java avec l'interface graphique Swing. Il a été réalisé dans le cadre d'un projet encadré à Polytech Lyon.

## Fonctionnalités
* **Double Mode de Grille** : Jouez sur une grille carrée classique ou testez grille hexagonale.
* **Architecture MVC Strict** : Le projet suit scrupuleusement le design pattern Modèle-Vue-Contrôleur pour assurer une séparation entre la logique métier et l'interface Swing.
* **Niveaux de Difficulté** : Trois modes (Facile, Moyen, Difficile) ajustant dynamiquement la taille de la grille et la densité de mines.
* **Aide IA Intégrée** : Un solveur peut être sollicité en cours de partie pour vous aider à progresser.
* **Système de Marquage** : Gestion des drapeaux pour les mines confirmées et des points d'interrogation pour les doutes.

## Documentation

* **[Présentation du projet](project-files/projet.pdf)** : Présentation des contraintes/consignes.
* **[Diagramme UML](project-files/Diagramme_UML.svg)** : Diagramme UML des différentes classes du projet.
* **[Rapport final](project-files/Rapport-DEMINEUR.pdf)** : Analyse détaillée des algorithmes et résultats.

## Structure du Projet

```text
DEMINEUR/
├── README.md
├── LICENSE
├── pom.xml
├── ressources/               # Assets
├── project-files/            # Rapports PDF
└── src/                      # Code source
    └── main/java/demineur
        ├── App.java
        ├── controllers/
        ├── models/
        └── views/
```

## Prérequis
* **Java 21** ou supérieur (configuré dans le `pom.xml`).
* **Maven** pour la gestion des dépendances et la compilation.

## Compilation

Pour compiler le projet et générer le fichier exécutable (.jar), utilise la commande suivante à la racine du projet :
```bash
mvn clean package
```

## Lancement

L'application se lance via le terminal avec la syntaxe suivante :
`java -cp .\target\demineur-1.0-SNAPSHOT.jar demineur.App [type_grille] [difficulté] [taille]`

* **Type de grille** (`carre` ou `hex`)
* **Difficulté** (`facile`, `moyen` ou `difficile`)
* **Taille** (un entier pour la longueur du côté)

**Exemples :**

* **Grille Hexagonale** (Facile, taille 6) :
```bash
java -cp .\target\demineur-1.0-SNAPSHOT.jar demineur.App hex facile 6
```

* **Grille Carrée** (Facile, taille 6) :
```bash
java -cp .\target\demineur-1.0-SNAPSHOT.jar demineur.App carre facile 6
```

## Commandes de jeu

* **Clic Gauche** : Découvrir une case. Attention, si c'est une mine, la partie s'arrête.

* **Clic Droit** (ou Ctrl + Clic) : Cycle de marquage : Case vide ➔ Drapeau ➔ Point d'interrogation.

* **Clic gauche sur une case révélée** : Déclenche l'aide de l'IA pour jouer le coup suivant de manière logique.

* **Clic droit sur une case révélée** : Affiche/cache la bordure (ensemble des cases pouvant être utilisées pour trouver le prochain coup logique).

* **Propagation automatique** : Si vous cliquez sur une zone vide (0 mine adjacente), toutes les cases vides voisines se découvrent automatiquement.

## Auteurs
* **Marius CISERANE**
* **Matthias BOULLOT**

## Licence
Ce projet est sous licence MIT - voir le fichier [LICENSE](LICENSE) pour plus de détails.
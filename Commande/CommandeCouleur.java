package jeu.Commande;

import jeu.JeuDeLaVie;
import jeu.Cellule.Cellule;
import jeu.Cellule.CelluleCouleur;
import java.awt.Color;

public class CommandeCouleur extends Commande {
    private Color couleur;
    private JeuDeLaVie jeu;
    private int x, y;

    public CommandeCouleur(Cellule c, Color couleur, JeuDeLaVie jeu, int x, int y) {
        this.cellule = c;
        this.couleur = couleur;
        this.jeu = jeu;
        this.x = x;
        this.y = y;
    }

    public void executer() {
        if (!(cellule instanceof CelluleCouleur)) {
            cellule = new CelluleCouleur(cellule, couleur, 0, 0);
            jeu.setGrilleXY(x, y, cellule);
        } else {
            ((CelluleCouleur) cellule).setCouleur(couleur);
        }
    }

    public Cellule getCelluleDecoree() {
        return cellule;
    }
}
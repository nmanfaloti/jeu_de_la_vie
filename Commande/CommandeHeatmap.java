package jeu.Commande;

import jeu.JeuDeLaVie;
import jeu.Cellule.Cellule;
import jeu.Cellule.CelluleCouleur;
import java.awt.Color;

public class CommandeHeatmap extends Commande {
    private int voisins;
    private JeuDeLaVie jeu;
    private int x, y;

    public CommandeHeatmap(Cellule c, int voisins, JeuDeLaVie jeu, int x, int y) {
        this.cellule = c;
        this.voisins = voisins;
        this.jeu = jeu;
        this.x = x;
        this.y = y;
    }

    public void executer() {
        Color couleur = getCouleurHeatmap(voisins);
        if (cellule instanceof CelluleCouleur) {
            ((CelluleCouleur) cellule).setCouleur(couleur);
        } else {
            cellule = new CelluleCouleur(cellule, couleur, x, y);
            if (jeu != null) {
                jeu.setGrilleXY(x, y, cellule);
            }
        }
    }
    private Color getCouleurHeatmap(int voisins) {
        switch(voisins) {
            case 0:
                return Color.BLUE;
            case 1:
                return new Color(0, 100, 255); // Bleu clair
            case 2:
                return Color.CYAN;
            case 3:
                return Color.CYAN;
            case 4:
                return Color.GREEN;
            case 5:
                return Color.YELLOW;
            case 6:
                return Color.ORANGE; // Orange
            case 7:
                return new Color(255, 69, 0); // Orange-Rouge
            case 8:
                return Color.RED; 
            default:
                return Color.BLACK;
        }
    }
}
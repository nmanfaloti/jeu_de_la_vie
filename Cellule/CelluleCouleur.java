package jeu.Cellule;

import jeu.JeuDeLaVie;
import jeu.Visiteur.Visiteur;
import java.awt.Color;

public class CelluleCouleur extends Cellule {
    private Cellule cellule;
    private Color couleur;

    public CelluleCouleur(Cellule cellule, Color couleur, int x, int y) {
        super(cellule.getEtat(), x, y);
        this.cellule = cellule;
        this.couleur = couleur;
    }

    @Override
    public void vit() {
        cellule.vit();
    }

    @Override
    public void meurt() {
        cellule.meurt();
    }

    @Override
    public boolean estVivante() {
        return cellule.estVivante();
    }

    @Override
    public int nombreVoisinesVivantes(JeuDeLaVie jeu) {
        return cellule.nombreVoisinesVivantes(jeu);
    }

    @Override
    public void accepte(Visiteur v) {
        cellule.accepte(v);
    }

    public Color getCouleur() {
        return couleur;
    }

    public void setCouleur(Color couleur) {
        this.couleur = couleur;
    }
}
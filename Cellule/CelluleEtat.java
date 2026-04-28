package jeu.Cellule;

import jeu.Visiteur.Visiteur;

public interface CelluleEtat {
    public CelluleEtat vit();
    public CelluleEtat meurt();
    public boolean estVivante();
    public void accepte(Visiteur v, Cellule c);
}

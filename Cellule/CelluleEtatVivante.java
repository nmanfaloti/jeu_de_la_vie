package jeu.Cellule;

import jeu.Visiteur.Visiteur;

public class CelluleEtatVivante implements CelluleEtat{
    private static final CelluleEtatVivante instance = new CelluleEtatVivante();
    private CelluleEtatVivante(){
    }

    public static CelluleEtatVivante getInstance(){
        return instance;
    }

    @Override
    public CelluleEtat vit(){
        return this;
    }

    @Override
    public CelluleEtat meurt(){
        return CelluleEtatMort.getInstance();
    }

    @Override
    public boolean estVivante(){
        return true;
    }

    @Override
    public void accepte(Visiteur v, Cellule c){
        v.visiteCelluleVivante(c);
    }
}

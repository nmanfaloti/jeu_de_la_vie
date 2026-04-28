package jeu.Cellule;

import jeu.Visiteur.Visiteur;

public class CelluleEtatMort implements CelluleEtat{
    private static final CelluleEtatMort instance = new CelluleEtatMort();
    private CelluleEtatMort(){

    }

    public static CelluleEtatMort getInstance(){
        return instance;
    }

    @Override
    public CelluleEtat vit(){
        return CelluleEtatVivante.getInstance();
    }
    @Override
    public CelluleEtat meurt(){
        return this;
    }
    @Override
    public boolean estVivante(){
        return false;
    }

    @Override
    public void accepte(Visiteur v, Cellule c){
        v.visiteCelluleMorte(c);
    }
}

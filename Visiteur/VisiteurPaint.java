package jeu.Visiteur;

import jeu.JeuDeLaVie;
import jeu.Cellule.Cellule;

public class VisiteurPaint extends Visiteur{
    
    public VisiteurPaint(JeuDeLaVie jeu){
        super(jeu);
    }

    @Override
    public void visiteCelluleVivante(Cellule c){

    }
    @Override
    public void visiteCelluleMorte(Cellule c){

    }
}

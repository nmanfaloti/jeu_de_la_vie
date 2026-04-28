package jeu.Visiteur;

import jeu.JeuDeLaVie;
import jeu.Cellule.Cellule;

public abstract class Visiteur {
    protected JeuDeLaVie jeu;

    public Visiteur(JeuDeLaVie jeu){
        this.jeu = jeu;
    }

    public abstract void visiteCelluleVivante(Cellule c);
    
    public abstract void visiteCelluleMorte(Cellule c);
}

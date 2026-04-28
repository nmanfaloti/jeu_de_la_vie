package jeu;

import jeu.Observateur.Observateur;

public class NumeroGeneration implements Observateur{
    private JeuDeLaVie jeu;
    private int num;
    
    public NumeroGeneration(JeuDeLaVie jeu){
        this.jeu = jeu;
        this.num = 0;
    }

    public void actualise(){
        System.out.println("Génération numéro : " + ++num + "| Cellule vivante : " + jeu.getCelluleVivantes());
    }
}

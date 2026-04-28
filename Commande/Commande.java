package jeu.Commande;

import jeu.Cellule.Cellule;

public abstract class Commande {
    protected Cellule cellule;

    abstract public void executer(); 
}

package jeu.Visiteur;

import jeu.JeuDeLaVie;
import jeu.Cellule.Cellule;
import jeu.Commande.CommandeMeurt;
import jeu.Commande.CommandeVit;

public class VisiteurHighLife extends Visiteur {

    public VisiteurHighLife(JeuDeLaVie jeu) {
        super(jeu);
    }

    @Override
    public void visiteCelluleVivante(Cellule c) {
        int voisins = c.nombreVoisinesVivantes(jeu);
        if (voisins < 2 || voisins > 3) {
            jeu.ajouteCommande(new CommandeMeurt(c));
        }
    }

    @Override
    public void visiteCelluleMorte(Cellule c) {
        int voisins = c.nombreVoisinesVivantes(jeu);
        if (voisins == 3 || voisins == 6) {
            jeu.ajouteCommande(new CommandeVit(c));
        }
    }
}
package jeu.Visiteur;

import jeu.JeuDeLaVie;
import jeu.Cellule.Cellule;
import jeu.Commande.CommandeHeatmap;
import jeu.Commande.CommandeMeurt;
import jeu.Commande.CommandeVit;

public class VisiteurHeatmap extends Visiteur {
    public VisiteurHeatmap(JeuDeLaVie jeu) {
        super(jeu);
    }

    @Override
    public void visiteCelluleVivante(Cellule c) {
        int voisins = c.nombreVoisinesVivantes(jeu);
        jeu.ajouteCommande(new CommandeHeatmap(c, voisins, jeu, c.getX(), c.getY()));

        if (voisins < 2 || voisins > 3) {
            jeu.ajouteCommande(new CommandeMeurt(c));
        }
    }

    @Override
    public void visiteCelluleMorte(Cellule c) {
        int voisins = c.nombreVoisinesVivantes(jeu);

        if (voisins == 3) {
            jeu.ajouteCommande(new CommandeVit(c));
        }
    }
}
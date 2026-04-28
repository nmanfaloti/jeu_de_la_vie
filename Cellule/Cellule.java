package jeu.Cellule;

import jeu.JeuDeLaVie;
import jeu.Visiteur.Visiteur;

public class Cellule {
    private CelluleEtat etat;
    private int x;
    private int y;

    public Cellule(CelluleEtat etat, int x, int y){
        this.etat = etat;
        this.x = x;
        this.y = y;
    }

    public void vit(){
        etat = etat.vit();
    }

    public void meurt(){
        etat = etat.meurt();
    }

    public boolean estVivante(){
        return etat.estVivante();
    }

    public CelluleEtat getEtat(){
        return etat;
    }

    public int getX(){
        return x;
    }

    public int getY(){
        return y;
    }

    public int nombreVoisinesVivantes(JeuDeLaVie jeu){
        int count = 0;

        int debutX = Math.max(0, x - 1);
        int debutY = Math.max(0, y - 1);

        int finX = Math.min(jeu.getXMax() - 1, x + 1);
        int finY = Math.min(jeu.getYMax() - 1, y + 1);

        for (int dy=debutY; dy<=finY; dy++){
            for (int dx=debutX; dx<=finX; dx++){
                //Ne pas ce compter sois meme
                if (dx == this.x && dy == this.y) continue;
                
                if (jeu.getGrilleXY(dx, dy).estVivante()) count++;
            }
        }

        return count;
    }

    public void accepte(Visiteur v){
        etat.accepte(v, this);
    }
}

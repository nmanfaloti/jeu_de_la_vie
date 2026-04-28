package jeu;

import javax.swing.JFrame;
import javax.swing.JScrollPane;

import java.awt.BorderLayout;
import java.awt.Color;
import java.util.ArrayList;
import java.util.List;

import jeu.Cellule.Cellule;
import jeu.Cellule.CelluleEtatMort;
import jeu.Cellule.CelluleEtatVivante;
import jeu.Commande.Commande;
import jeu.Commande.CommandeMeurt;
import jeu.Commande.CommandeVit;
import jeu.Observateur.Observable;
import jeu.Observateur.Observateur;
import jeu.Toolbar.ToolBar;
import jeu.Visiteur.Visiteur;
import jeu.Visiteur.VisiteurClassique;
import jeu.Visiteur.VisiteurDayAndNight;
import jeu.Visiteur.VisiteurHeatmap;
import jeu.Visiteur.VisiteurHighLife;
import jeu.Visiteur.VisiteurPaint;
import jeu.Visiteur.VisiteurSeed;

public class JeuDeLaVie implements Observable{
    private Cellule grille[][];
    private int xMax;
    private int yMax;
    private int celluleVivantes = 0; 
    private int gameSpeed = 500;
    private double pDensity;

    private JeuDeLaVieUI jeuUI;
    private Color celluleColor = Color.BLACK;

    private List<Observateur> observateurs = new ArrayList<>();
    private List<Commande> commandes;
    private Visiteur visiteur;

    private boolean pause = false;


    public JeuDeLaVie(int xMax,int yMax){
        this.yMax = yMax;
        this.xMax = xMax;
        this.grille = new Cellule[yMax][xMax]; 
        this.commandes = new ArrayList<>(yMax * xMax);
        this.pDensity = 0.5;
    }

    public static void main (String[] args){
        int size = 250;
        int cellSize = 3;

        JeuDeLaVie jeu = new JeuDeLaVie(size, size);
        jeu.jeuUI = new JeuDeLaVieUI(jeu, cellSize);
        ToolBar toolBar = new ToolBar(jeu);

        JFrame frame = new JFrame("Jeux de la vie");
        int width = size * cellSize;
        int height = size * cellSize + toolBar.getPreferredSize().height;

        frame.setSize(width, height);
        
        JScrollPane scrollPane = new JScrollPane(jeu.jeuUI);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_ALWAYS);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        
        frame.add(scrollPane);
        frame.setVisible(true);

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(toolBar, BorderLayout.PAGE_START);
        
        jeu.attacheObservateur(jeu.jeuUI);
        jeu.attacheObservateur(new NumeroGeneration(jeu));
        jeu.visiteur = new VisiteurClassique(jeu);
        
        jeu.initialiserGrille();
        while (true) {
            try {
                Thread.sleep(jeu.gameSpeed);
            } catch (InterruptedException e){
                e.printStackTrace();
            }

            jeu.calculerGenerationSuivante();
        }
    }

    public void initialiserGrille(){
        for(int y=0;y<xMax;y++){
            for(int x=0;x<yMax;x++){
                double proba = Math.random();
                if (proba > pDensity) {
                    grille[y][x] = new Cellule(CelluleEtatVivante.getInstance(),y ,x);
                    celluleVivantes++;
                }else{
                    grille[y][x] = new Cellule(CelluleEtatMort.getInstance(),y ,x);
                }
            }
        }
        notifieObservateurs();
    }

    public Cellule getGrilleXY(int x,int y){
        if (x < 0 || x >= xMax) {
            throw new IndexOutOfBoundsException("x invalide : x=" + x );
        }
        if (y < 0 || y >= yMax) {
            throw new IndexOutOfBoundsException("y invalide : y=" + y);
        }

        return grille[y][x];
    }

    public void setGrilleXY(int x, int y, Cellule cellule){
        if (x < 0 || x >= xMax) {
            throw new IndexOutOfBoundsException("x invalide : x=" + x );
        }
        if (y < 0 || y >= yMax) {
            throw new IndexOutOfBoundsException("y invalide : y=" + y);
        }
        grille[y][x] = cellule;
    }

    public int getXMax(){
        return xMax;
    }

    public int getYMax(){
        return yMax;
    }

    @Override
    public List<Observateur> getObservateurs(){
        return observateurs;
    }

    public int getCelluleVivantes(){
        return this.celluleVivantes;
    }

    public JeuDeLaVieUI getJeuUI(){
        return jeuUI;
    }

    public Color getCelluleColor(){
        return celluleColor;
    }

    public void setCelluleColor(Color color){
        this.celluleColor = color;
        notifieObservateurs();
    }

    public void ajouteCommande(Commande c){
        commandes.add(c);
    }

    public void changeDensity(double p){
        this.pDensity = p;
        this.celluleVivantes = 0;
        commandes.clear();
        initialiserGrille();
    }

    public void executeCommandes(){
        // Copy de commande pour eviter que l'on itere sur commande qui se fait modifié
        List<Commande> copy = new ArrayList<>(commandes);

        for (Commande c : copy) {
            if (c instanceof CommandeVit){
                celluleVivantes++;
            }else if (c instanceof CommandeMeurt){
                celluleVivantes--;
            }
            c.executer();
        }
        commandes.clear();
    }

    public void distribueVisiteur(){
        for(int y=0;y<xMax;y++){
            for(int x=0;x<yMax;x++){
                grille[y][x].accepte(visiteur);
            }
        }
    }

    public void calculerGenerationSuivante(){
        if (pause) return;

        distribueVisiteur();
        executeCommandes();
        notifieObservateurs();
    }

    public void nextGeneration(){
        if (!pause) return;

        distribueVisiteur();
        executeCommandes();
        notifieObservateurs();
    }

    public Boolean changePause(){
        pause = !pause;
        return pause;
    }

    public void setZoom(int zoom){
        this.jeuUI.setCellSize(zoom);
    }

    public int getGameSpeed(){
        return this.gameSpeed;
    }

    public void setGameSpeed(int speed){
        if (speed < 1) return;

        this.gameSpeed = speed;
    }

    public void viderGrille(){
        for(int y=0; y<yMax; y++){
            for(int x=0; x<xMax; x++){
                grille[y][x].meurt();
            }
        }
        celluleVivantes = 0;
        notifieObservateurs();
    }

    public void changeRule(String rule) {
        switch (rule) {
            case "HighLife":
                this.visiteur = new VisiteurHighLife(this);
                break;
            case "Day & Night":
                this.visiteur = new VisiteurDayAndNight(this);
                break;
            case "Seed":
                this.visiteur = new VisiteurSeed(this);
                break;
            case "Paint":
                this.visiteur = new VisiteurPaint(this);
                this.jeuUI.setPaintMode(true);
                viderGrille();
                break;
            case "HeatMap":
                this.visiteur = new VisiteurHeatmap(this);
                break;
            default:
                this.visiteur = new VisiteurClassique(this); 
                break;
        }
        System.out.println("Règle changée : " + rule);
    }
}

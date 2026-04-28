package jeu;

import java.awt.Component;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;

import jeu.Cellule.Cellule;
import jeu.Cellule.CelluleCouleur;
import jeu.Commande.CommandeCouleur;
import jeu.Commande.CommandeMeurt;
import jeu.Commande.CommandeVit;
import jeu.Observateur.Observateur; 

public class JeuDeLaVieUI extends Component implements Observateur, MouseListener, MouseMotionListener{
    private JeuDeLaVie jeu;
    private int cellSize;
    private boolean paintMode = false;
    private boolean paintVie = true; 
    
    public JeuDeLaVieUI(JeuDeLaVie jeu, int cellSize){
        this.jeu = jeu;
        this.cellSize = cellSize;
        setPreferredSize(new Dimension(jeu.getXMax() * cellSize, jeu.getYMax() * cellSize));
        addMouseListener(this);
        addMouseMotionListener(this);
    }

    public void actualise(){
        repaint();
    }

    public void paint(Graphics g){
        super.paint(g);
        for (int x=0; x<jeu.getXMax(); x++){
            for (int y=0;y < jeu.getYMax(); y++){
                Cellule cellule = jeu.getGrilleXY(x, y);
                if (cellule != null && cellule.estVivante()){
                    if (cellule instanceof CelluleCouleur){
                        g.setColor(((CelluleCouleur) cellule).getCouleur());
                    } else {
                        g.setColor(jeu.getCelluleColor());
                    }
                    g.fillOval(x * cellSize, y * cellSize, cellSize, cellSize);
                }
            }
        }
    }

    public int getCellSize(){
        return cellSize;
    }

    public void setCellSize(int i){
        cellSize = i;
        setPreferredSize(new Dimension(jeu.getXMax() * cellSize, jeu.getYMax() * cellSize));
        revalidate();
    }

    public void setPaintMode(boolean b){
        this.paintMode = b;
    }

    private void paintCell(int pixelX, int pixelY){
        int x = pixelX / cellSize;
        int y = pixelY / cellSize;
        
        if (x >= 0 && x < jeu.getXMax() && y >= 0 && y < jeu.getYMax()){
            Cellule cellule = jeu.getGrilleXY(x, y);
            
            if (paintVie){
                if (cellule.estVivante()){
                    jeu.ajouteCommande(new CommandeMeurt(cellule));
                }
                CommandeCouleur decore = new CommandeCouleur(cellule, jeu.getCelluleColor(), jeu, x, y);
                jeu.ajouteCommande(decore);
                jeu.ajouteCommande(new CommandeVit(cellule));
            } else if (cellule.estVivante()){
                jeu.ajouteCommande(new CommandeMeurt(cellule));
            }
            jeu.executeCommandes();
            repaint();
        }
    }

    @Override
    public void mousePressed(MouseEvent e){
        if (paintMode){
            if (e.getButton() == MouseEvent.BUTTON1){
                paintVie = true;
                paintCell(e.getX(), e.getY());
            } else if (e.getButton() == MouseEvent.BUTTON3){
                paintVie = false;
                paintCell(e.getX(), e.getY());
            }
        }
    }


    @Override
    public void mouseDragged(MouseEvent e){
        if (paintMode){
            paintCell(e.getX(), e.getY());
        }
    }

    @Override
    public void mouseClicked(MouseEvent e){}

    @Override
    public void mouseReleased(MouseEvent e){}

    @Override
    public void mouseEntered(MouseEvent e){}

    @Override
    public void mouseExited(MouseEvent e){}

    @Override
    public void mouseMoved(MouseEvent e){}
}

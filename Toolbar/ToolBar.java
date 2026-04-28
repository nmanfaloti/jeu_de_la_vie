package jeu.Toolbar;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JColorChooser;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSlider;
import javax.swing.JToolBar;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

import jeu.JeuDeLaVie;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ToolBar extends JPanel implements ActionListener, ChangeListener {
    private JButton pauseButton;
    private JButton nextButton;
    private JSlider zoomSlider;
    private JSlider speedSlider;
    private JButton colorButton;
    private JComboBox<String> regleButton;
    private JComboBox<String> densityButton;
    private JCheckBox paintCheckBox;

    private JeuDeLaVie jeu;
    private int initialCellSize;
    private int initialGameSpeed;

    public ToolBar(JeuDeLaVie jeu) {
        super(new BorderLayout());
        this.jeu = jeu;
        this.initialCellSize = jeu.getJeuUI().getCellSize();
        this.initialGameSpeed = jeu.getGameSpeed();

        JToolBar toolBar = new JToolBar("Jeu de la vie toolbar");
        toolBar.setLayout(new BoxLayout(toolBar, BoxLayout.X_AXIS));
        toolBar.add(Box.createHorizontalGlue());

        pauseButton = createButton("Pause", toolBar);
        pauseButton.setMaximumSize(new Dimension(100, 30));

        nextButton = createButton("Suivant", toolBar);

        zoomSlider = new JSlider(initialCellSize, initialCellSize * 5, initialCellSize); 
        zoomSlider.setMaximumSize(new Dimension(200,50));
        zoomSlider.addChangeListener(this);
        toolBar.add(new JLabel("Zoom: "));
        toolBar.add(zoomSlider);

        speedSlider = new JSlider(initialGameSpeed/4, initialGameSpeed * 2, initialGameSpeed); 
        speedSlider.setMaximumSize(new Dimension(200,50));
        speedSlider.addChangeListener(this);
        toolBar.add(new JLabel("Vitesse: "));
        toolBar.add(speedSlider);

        colorButton = createButton("Couleur", toolBar);
        colorButton.setMaximumSize(new Dimension(100, 30));

        paintCheckBox = new JCheckBox("Dessin");
        paintCheckBox.addActionListener(this);
        paintCheckBox.setMaximumSize(new Dimension(100, 30));
        toolBar.add(paintCheckBox);

        regleButton = new JComboBox<>(new String[] { "Default", "HighLife", "Day & Night", "Seed", "Paint", "HeatMap"});
        regleButton.addActionListener(this);
        toolBar.add(new JLabel("Règle: "));
        toolBar.add(regleButton);

        densityButton = new JComboBox<>(new String[] { "Faible", "Moyenne", "Elevee" });
        densityButton.setSelectedItem("Moyenne");
        densityButton.addActionListener(this);
        toolBar.add(new JLabel("Densité: "));
        toolBar.add(densityButton);

        toolBar.add(Box.createHorizontalGlue());

        add(toolBar, BorderLayout.PAGE_START);
    }

    private JButton createButton(String text, JToolBar toolBar) {
        JButton button = new JButton(text);
        button.addActionListener(this);
        toolBar.add(button);
        return button;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object source = e.getSource();

        if (source == pauseButton) {
            if (jeu.changePause()){
                pauseButton.setText("Reprendre");
            }else{
                pauseButton.setText("Pause");
            }
        }else if (source == nextButton){
            jeu.nextGeneration();
        } else if (source == paintCheckBox) {
            jeu.getJeuUI().setPaintMode(paintCheckBox.isSelected());
        } else if (source == colorButton) {
            Color selectedColor = JColorChooser.showDialog(this, "Choisir la couleur", jeu.getCelluleColor());
            if (selectedColor != null) {
                jeu.setCelluleColor(selectedColor);
            }
        } else if (source == regleButton) {
            String selectedRule = (String) regleButton.getSelectedItem();
            jeu.changeRule(selectedRule);
            if (selectedRule == "Paint") {
                zoomSlider.setValue(6);
                jeu.setZoom(6);
                paintCheckBox.setSelected(true);
            }
        } else if (source == densityButton) {
            String selectedDensity = (String) densityButton.getSelectedItem();
            double density = 0;
            switch (selectedDensity) {
                case "Faible":
                    density = 0.80; 
                    break;
                case "Moyenne":
                    density = 0.5;
                    break;
                case "Elevee":
                    density = 0.2;
                    break;
            }
            jeu.changeDensity(density);
        }
    }

    @Override
    public void stateChanged(ChangeEvent e) {
        if (e.getSource() == zoomSlider) {
            int zoomLevel = zoomSlider.getValue();
            jeu.setZoom(zoomLevel); 
        } else if (e.getSource() == speedSlider){
            int speedValue = speedSlider.getMaximum() - speedSlider.getValue();
            jeu.setGameSpeed(speedValue);
        }
    }
}
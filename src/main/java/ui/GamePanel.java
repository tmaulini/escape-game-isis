/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ui;

import engine.GameManager;
import java.awt.BorderLayout;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.SwingConstants;
import model.Puzzle;
import java.awt.Image;
import model.Scenario;

/**
 *
 * @author Thomas Maulini
 */
public class GamePanel extends JFrame {
    private JLabel imageLabel;
    private LabelAndResponse interaction;
    private GameManager manager;
    private String idActuel;
    
    public GamePanel(GameManager manager) {
        super("Scénario : " + manager.getScenarioActuel().title);
        this.manager = manager;
        this.imageLabel = new JLabel("", SwingConstants.CENTER);
        this.interaction = new LabelAndResponse(this);
        
        this.setLayout(new BorderLayout());
        this.add(imageLabel, BorderLayout.CENTER);
        this.add(interaction, BorderLayout.SOUTH);
        
        allerA(manager.getScenarioActuel().start);
        this.pack();
    }
    
    public void allerA(String id) {
        if (id.equals("end_loose")) {
            JOptionPane.showMessageDialog(this,
                    "Perdu ! L'hôpital abandonné vous a eu! ",
                    "PERDUUUUU",
                    JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        
        if (id.equals("end_win")){
            JOptionPane.showMessageDialog(this,
                    "Vous avez vaincu l'hôpital abandonné!!!!",
                    "BRAVOOOOO "+manager.getPseudo(),
                    JOptionPane.INFORMATION_MESSAGE);
        }
            
        this.idActuel = id;
        Puzzle p = manager.getScenarioActuel().puzzles.get(id);

        // Générer par IA (afficher une image sur la fenêtre)
        if (p != null) {
            java.io.File imgFile = new java.io.File(manager.getDossierScenario(), p.image);
            if (imgFile.exists()) {
                imageLabel.setIcon(new ImageIcon(new ImageIcon(imgFile.getAbsolutePath())
                        .getImage().getScaledInstance(450, 300, Image.SCALE_SMOOTH)));
            } else { // Si pas d'image trouvé pour l'énigme
                System.out.println("Manque Image"); // Affichage console

                imageLabel.setIcon(null); // Enlève la précédente image
                imageLabel.setText("Image non trouvée : " + p.image); // Remplace l'image par du texte "Image non trouvée" avec la localisation de l'image
            }
            interaction.actualiser(p);
        }
    }
    
    public void verfiReponse(String reponse) {
        Puzzle p = manager.getScenarioActuel().puzzles.get(idActuel);
        String destination = p.routes.get(reponse);
        if (destination == null){
            destination = p.routes.get("*");
        }
        
        if (destination != null){
            allerA(destination);
        } else {
            JOptionPane.showMessageDialog(this, "Et non c'est la mauvaise réponse !!!");
        }
    }
}

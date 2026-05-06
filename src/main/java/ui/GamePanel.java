/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ui;

import com.sun.source.tree.BreakTree;
import engine.GameManager;
import excepts.PuzzleIntrouvableException;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.SwingConstants;
import model.Puzzle;
import java.awt.Image;
import javax.swing.JButton;
import javax.swing.JPanel;

/**
 *
 * @author Thomas Maulini
 */
public class GamePanel extends JFrame {

    private JLabel imageLabel;
    private LabelAndResponse interaction;
    private GameManager manager;
    private String idActuel;
    private boolean erreurFatale=false;

    public GamePanel(GameManager manager) {
        super("Scénario : " + manager.getScenarioActuel().title + " - Joueur : " + manager.getPseudo());
        this.manager = manager;
        this.setSize(900, 700);
        this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        this.getContentPane().setBackground(new Color(25, 25, 25));
        this.setup();
    }
    
    public boolean hasErreurFatale() {
        return erreurFatale;
    }

    private void setup() {
        this.setLayout(new BorderLayout());

        // PANEL DU HAUT
        JPanel topPanel = new JPanel();
        topPanel.setLayout(new BorderLayout());
        topPanel.setOpaque(false);

        JLabel labelTitre = new JLabel(" Escape Game : " + manager.getScenarioActuel().title);
        labelTitre.setFont(new Font("Courier New", Font.BOLD, 14));
        labelTitre.setForeground(Color.WHITE);

        JButton btnAbandon = new JButton("ABANDONNER");
        btnAbandon.setFont(new Font("Courier New", Font.BOLD, 12));
        btnAbandon.setBackground(new Color(192, 57, 43));
        btnAbandon.setForeground(Color.WHITE);
        btnAbandon.setFocusPainted(false);

        btnAbandon.addActionListener(e -> confirmerAbandon());

        topPanel.add(labelTitre, BorderLayout.WEST);
        topPanel.add(btnAbandon, BorderLayout.EAST);
        this.add(topPanel, BorderLayout.NORTH);

        // --- RESTE DE L'INTERFACE ---
        this.imageLabel = new JLabel("", SwingConstants.CENTER);
        this.imageLabel.setForeground(Color.WHITE);

        this.interaction = new LabelAndResponse(this);
        this.interaction.setOpaque(false);

        this.add(imageLabel, BorderLayout.CENTER);
        this.add(interaction, BorderLayout.SOUTH);

        allerA(manager.getScenarioActuel().start);
        if (!erreurFatale) {
            this.setLocationRelativeTo(null);
        }
    }

    public void allerA(String id) {
        if (id.equals("end_lose")) {
            JOptionPane.showMessageDialog(this,
                    "Vous avez perdu la game!" ,
                    "PERDUUUUU " + manager.getPseudo(),
                    JOptionPane.INFORMATION_MESSAGE);
            this.dispose();
            return;
        }

        if (id.equals("end_win")) {
            JOptionPane.showMessageDialog(this,
                    "Vous avez réussi à vous échapper!",
                    "BRAVOOOOO " + manager.getPseudo(),
                    JOptionPane.INFORMATION_MESSAGE);
            this.dispose();
            return;
        }
        
        try {
            Puzzle p = manager.getScenarioActuel().puzzles.get(id);

            if (p == null) { // lève une exception si trouve pas l'énigme
                throw new PuzzleIntrouvableException("L'énigme '" + id + "' est introuvable dans le scénario.");
            }

            this.idActuel = id;

            // vérif image (Généré par IA)
            java.io.File imgFile = new java.io.File(manager.getDossierScenario(), p.image);
            if (imgFile.exists()) {
                imageLabel.setIcon(new ImageIcon(new ImageIcon(imgFile.getAbsolutePath())
                    .getImage().getScaledInstance(850, 700, Image.SCALE_SMOOTH)));
            } else {
                imageLabel.setText("Image manquante : " + p.image);
                imageLabel.setBackground(Color.WHITE);
                imageLabel.setForeground(Color.RED);
            }
            interaction.actualiser(p);
        } catch (PuzzleIntrouvableException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Erreur de Navigation", JOptionPane.ERROR_MESSAGE);
            this.erreurFatale = true; // ← AJOUT : on lève le flag
            this.dispose();
        }
    }

    public void verifReponse(String reponse) {
        Puzzle p = manager.getScenarioActuel().puzzles.get(idActuel);

        String cle = reponse;
        if (p != null && p.type.equals("text")) {
            cle = reponse.toLowerCase();
        }

        String destination = p.routes.get(cle);
        if (destination == null) {
            destination = p.routes.get("*");
        }

        if (destination != null && !destination.isEmpty()) {
            allerA(destination);
        } else {
            System.out.println("Erreur : La destination pour '" + cle + "' est vide ou introuvable !");
            JOptionPane.showMessageDialog(this, "Ce chemin ne mène nulle part (ID manquant dans le JSON).");
        }
    }

    private void confirmerAbandon() {
        int reponse = JOptionPane.showConfirmDialog(
                this,
                "Êtes-vous sûr de vouloir abandonner la partie ?",
                "Confirmation d'abandon",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
        );

        if (reponse == JOptionPane.YES_OPTION) {
            JOptionPane.showMessageDialog(this, "Partie terminée par abandon");
            this.dispose();
        }
    }
}

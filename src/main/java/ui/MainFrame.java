/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ui;

import engine.GameManager;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.io.File;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

/**
 *
 * @author Thomas Maulini
 */
public class MainFrame extends JFrame {

    private GameManager manager;
    private JLabel pseudoLabel;
    private JLabel selectScenariosLabel;
    private JTextField pseudoField;
    private JButton loadBtn;
    private JButton startBtn;
    private File currentScenarioDir;

    public MainFrame() {
        super("Escape Game");
        manager = new GameManager();
        this.setSize(500, 400);
        this.setResizable(false); // NE PEUT PAS METTRE LA FENETRE EN PLEIN ECRAN
        this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        this.setup();
        this.setVisible(true);
    }

    private void setup() {
        this.setLayout(new GridLayout(4, 1));

        // -- TITRE --
        JLabel titre = new JLabel("ESCAPE GAME", SwingConstants.CENTER);
        titre.setFont(new Font("Courier New", Font.BOLD, 28));
        this.add(titre);

        // -- PSEUDO PANEL --
        JPanel pseudoPanel = new JPanel();
        pseudoPanel.setLayout(new FlowLayout(FlowLayout.CENTER));
        pseudoPanel.setBorder(BorderFactory.createTitledBorder("Informations de jeu"));

        //CONTENU DU pseudoPanel
        pseudoLabel = new JLabel("Pseudo: ");
        pseudoLabel.setFont(new Font("Courier New", Font.PLAIN, 14));
        pseudoField = new JTextField(15);

        //AJOUTS
        pseudoPanel.add(pseudoLabel);
        pseudoPanel.add(pseudoField);
        this.add(pseudoPanel);

        // -- SLECCTION SCENARIO --
        JPanel loadPanel = new JPanel(new GridLayout(2, 1));
        loadBtn = new JButton("Charger un scenario (.zip)");
        loadBtn.setFont(new Font("Courier New", Font.BOLD, 12));
        loadBtn.addActionListener(e -> selectScenario()); // Bouton cliqué => lance méthode selectScenario()

        selectScenariosLabel = new JLabel("Aucun scenario sélectionné", SwingConstants.CENTER);
        selectScenariosLabel.setFont(new Font("Courier New", Font.ITALIC, 11));

        loadPanel.add(loadBtn);
        loadPanel.add(selectScenariosLabel);

        this.add(loadPanel);

        // -- BOUTON DEMARRER --
        startBtn = new JButton("Démarrer la game");
        startBtn.setFont(new Font("Courier New", Font.BOLD, 16));
        startBtn.setBackground(new Color(46, 204, 113));
        startBtn.setForeground(Color.WHITE);
        startBtn.addActionListener(e -> startGame());

        this.add(startBtn);
    }

    private void selectScenario() {
        JFileChooser chooser = new JFileChooser();      // Fenêtre pour sélectionner le dossier
        chooser.setFileSelectionMode(JFileChooser.FILES_AND_DIRECTORIES);
        if (chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            currentScenarioDir = chooser.getSelectedFile();
            selectScenariosLabel.setText("Scénario chargé: " + currentScenarioDir.getName());
        }
    }

    private void startGame() {
        String pseudo = pseudoField.getText();
        if (pseudo.isEmpty()) {                          // Si pas de pseudo -> popup erreur
            JOptionPane.showMessageDialog(this,
                    "Veuillez saisir un pseudo",
                    "Erreur",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (currentScenarioDir == null) {               // Si pas de scenario charger -> popup erreur
            JOptionPane.showMessageDialog(this,
                    "Veuillez choisir un scenario",
                    "Erreur",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        System.out.println("Lancement du jeu par " + pseudo);

        try { // on essaye de charger le scénario
            manager.setPseudo(pseudo);
            manager.chargerScenario(currentScenarioDir); 

            GamePanel gameWindow = new GamePanel(manager);
            gameWindow.setVisible(true);
            this.dispose();

        } catch (Exception e) {               // Si pas de scenario charger -> popup erreur
            JOptionPane.showMessageDialog(this,
                    "Erreur de chargement : " + e.getMessage(),
                    "Echec chargmement",
                    JOptionPane.ERROR_MESSAGE);
        }
    }
}

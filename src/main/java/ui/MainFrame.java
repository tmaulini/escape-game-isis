/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ui;

import engine.GameManager;
import java.awt.GridLayout;
import java.io.File;
import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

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
        this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        this.setLayout(new GridLayout(4, 1));
        this.setup();
        this.setVisible(true);
    }

    private void setup() {
        JPanel pseudoPanel = new JPanel();
        pseudoLabel = new JLabel("Pseudo: ");
        pseudoField = new JTextField(15);
        pseudoPanel.add(pseudoLabel);
        pseudoPanel.add(pseudoField);
        this.add(pseudoPanel);

        loadBtn = new JButton("Charger un scenario (.zip)");
        loadBtn.addActionListener(e -> selectScenario());

        selectScenariosLabel = new JLabel("Aucun scenario sélectionné", SwingConstants.CENTER);

        this.add(loadBtn);
        this.add(selectScenariosLabel);

        startBtn = new JButton("Démarrer la game");
        startBtn.addActionListener(e -> startGame());
        this.add(startBtn);
    }

    private void selectScenario() {
        JFileChooser chooser = new JFileChooser();
        chooser.setFileSelectionMode(JFileChooser.FILES_AND_DIRECTORIES);
        if (chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            currentScenarioDir = chooser.getSelectedFile();
            selectScenariosLabel.setText("Scénario: " + currentScenarioDir.getName());
        }
    }

    private void startGame() {
        String pseudo = pseudoField.getText();
        if (pseudo.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Veuillez saisir un pseudo",
                    "Erreur",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (currentScenarioDir == null) {
            JOptionPane.showMessageDialog(this,
                    "Veuillez choisir un scenario",
                    "Erreur",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        System.out.println("Lancement du jeu par " + pseudo);

        manager.setPseudo(pseudo);
        manager.chargerScenario(currentScenarioDir);

        if (manager.getScenarioActuel() != null) {
            GamePanel gameWindow = new GamePanel(manager);
            gameWindow.setVisible(true);
        } else {
            System.out.println("ERREUR: scenario non chargé !");
        }
    }
}
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ui;

import java.awt.GridLayout;
import java.io.File;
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
public class MainFrame extends JFrame{
    
    private JLabel pseudoLabel;
    private JLabel selectScenariosLabel;
    private JTextField pseudoField;
    private JButton loadBtn;
    private JButton startBtn;
    private File currentScenarioDir;
    
    public MainFrame(){
        super("Escape Game");
        this.setSize(500, 400);
        this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        this.setLayout(new GridLayout(4, 1));
        this.setup();
        this.setVisible(true);
    }

    private void setup() {
        // -- PSEUDO PANEL --
        JPanel pseudoPanel = new JPanel();
        
        //CONTENU DU pseudoPanel
        pseudoLabel = new JLabel("Pseudo: ");
        pseudoField = new JTextField(15);
        
        //AJOUTS
        pseudoPanel.add(pseudoLabel);
        pseudoPanel.add(pseudoField);
        this.add(pseudoPanel);
        
        // -- SLECCTION SCENARIO --
        loadBtn = new JButton("Charger un scenario (.zip)");
        loadBtn.addActionListener(e -> selectScenario()); // Bouton cliqué => lance méthode selectScenario()
        
        selectScenariosLabel = new JLabel("Aucun scenario sélectionné", SwingConstants.CENTER);
        
        this.add(loadBtn);
        this.add(selectScenariosLabel);
        
        // -- BOUTON DEMARRER --
        startBtn = new JButton("Démarrer la game");
        startBtn.addActionListener(e -> startGame());
        
        this.add(startBtn);
    }

    private void selectScenario() {
        JFileChooser chooser = new JFileChooser();      // Fenêtre pour sélectionner le dossier
        chooser.setFileSelectionMode(JFileChooser.FILES_AND_DIRECTORIES);
        if (chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION){
            currentScenarioDir = chooser.getSelectedFile();
            selectScenariosLabel.setText("Scénario:" + currentScenarioDir.getName());
        }
        
    }

    private void startGame() {
        String pseudo = pseudoField.getText();
        if (pseudo.isEmpty()){                          // Si pas de pseudo -> popup erreur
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
    }
    
}

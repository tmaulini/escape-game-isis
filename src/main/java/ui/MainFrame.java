/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ui;

import java.awt.GridLayout;
import java.io.File;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

 /**
 *
 * @author Thomas Maulini
 */
public class MainFrame extends JFrame{
    
    private JLabel pseudoLabel;
    private JTextField pseudoField;
    private JLabel selectScenariosLabel;
    private File currentScenarioDir;
    
    public MainFrame(){
        super("Escape Game");
        this.setSize(500, 400);
        this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        this.setLayout(new GridLayout(4, 1));
        this.setup();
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
        JButton chargerBtn = new JButton("Charger un scenario (.zip)");
        chargerBtn.addActionListener(e -> selectScenario()); // Bouton cliqué => lance méthode selectScenario()
        this.add(chargerBtn);
        
        selectScenariosLabel = new JLabel("Aucun scenario sélectionné", SwingConstants.CENTER);
       
        
    }

    private void selectScenario() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
}

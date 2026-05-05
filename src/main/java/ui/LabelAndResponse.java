/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ui;

import java.awt.Font;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import model.Puzzle;

/**
 *
 * @author Thomas Maulini
 */
public class LabelAndResponse extends JPanel {
    private JLabel labelPrompt;
    private JPanel interactionPanel;
    private GamePanel parent;
    
    public LabelAndResponse(GamePanel p){
        this.parent=p;
        setup();
    }

    private void setup() {
        this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        
        labelPrompt = new JLabel("Enigme", SwingConstants.CENTER);
        labelPrompt.setFont(new Font("Arial", Font.BOLD, 14)); // Changement de police pour Arial, gras et taille 14
        
        interactionPanel = new JPanel();
        
        this.add(labelPrompt);
        this.add(interactionPanel);
    }
    
    public void actualiser(Puzzle p){
        labelPrompt.setText(p.prompt);
        interactionPanel.removeAll();
        
        if("qcm".equals(p.type)){
            for (String choix : p.choices){
                JButton b =  new JButton(choix);
                b.addActionListener((e) -> {
                    parent.verfiReponse(choix);
                });
                interactionPanel.add(b);
            }
        } else if ("boolean".equals(p.type)){
            JButton vrai = new JButton("Vrai");
            JButton faux = new JButton("Faux");
            vrai.addActionListener((e) -> {
                parent.verfiReponse("true");
            });
            faux.addActionListener((e) -> {
                parent.verfiReponse("false");
            });
            interactionPanel.add(vrai);
            interactionPanel.add(faux);
        } else {
            JTextField fieldAutre = new JTextField(15);
            JButton btnValider = new JButton("Valider");
            btnValider.addActionListener((e) -> {
                parent.verfiReponse(fieldAutre.getText());
            });
            interactionPanel.add(fieldAutre);
            interactionPanel.add(btnValider);
        }
        this.revalidate();
        this.repaint();
    }
}

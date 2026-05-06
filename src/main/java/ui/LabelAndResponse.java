/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ui;

import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import model.Puzzle;

import javax.swing.JPanel;

/**
 *
 * @author Thomas Maulini
 */
public class LabelAndResponse extends JPanel {

    private JTextArea labelPrompt;
    private JPanel interactionPanel;
    private GamePanel parent;

    public LabelAndResponse(GamePanel p) {
        this.parent = p;
        setup();
    }

    private void setup() {
        this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        
        labelPrompt = new JTextArea(); // JTextArea et non JLabel sinon on peut pas revenir à la ligne si le prompt est trop long
        labelPrompt.setFont(new Font("Courier New", Font.BOLD, 16));
        labelPrompt.setForeground(Color.WHITE);
        labelPrompt.setOpaque(false);           // fond transparent comme un label
        labelPrompt.setEditable(false);         // lecture seule
        labelPrompt.setFocusable(false);        // pas de focus clavier
        labelPrompt.setLineWrap(true);          // retour à la ligne automatique
        labelPrompt.setWrapStyleWord(true);     // coupe sur les mots entiers
        labelPrompt.setAlignmentX(Component.CENTER_ALIGNMENT);
        labelPrompt.setMaximumSize(new Dimension(800, Integer.MAX_VALUE));
        
        interactionPanel = new JPanel();
        interactionPanel.setOpaque(false);
        interactionPanel.setMaximumSize(new Dimension(800, 100));

        this.add(labelPrompt);
        
        this.add(interactionPanel);
    }

    public void actualiser(Puzzle p) {
        labelPrompt.setText(p.prompt);
        interactionPanel.removeAll();

        if("qcm".equals(p.type)) {
            for (String choix : p.choices) {
                JButton b = new JButton(choix);
                b.addActionListener((e) -> {
                    parent.verifReponse(choix);
                });
                interactionPanel.add(b);
            }
        } else if ("boolean".equals(p.type)) {
            JButton vrai = new JButton("OUI");
            JButton faux = new JButton("NON");
            vrai.addActionListener((e) -> {
                parent.verifReponse("true");
            });
            faux.addActionListener((e) -> {
                parent.verifReponse("false");
            });
            interactionPanel.add(vrai);
            interactionPanel.add(faux);
        } else {
            JTextField fieldAutre = new JTextField(15);
            JButton btnValider = new JButton("Valider");
            btnValider.addActionListener((e) -> {
                parent.verifReponse(fieldAutre.getText());
            });
            interactionPanel.add(fieldAutre);
            interactionPanel.add(btnValider);
        }
        this.revalidate();
        this.repaint();
    }
}

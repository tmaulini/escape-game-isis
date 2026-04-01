/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ui;

import java.awt.Component;
import java.awt.Font;
import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

/**
 *
 * @author Thomas Maulini
 */
public class LabelAndResponse extends JPanel {
    private final String prompt;
    private JLabel labelPrompt;
    private JTextField textFieldResponse;
    
    public LabelAndResponse(String prompt){
        this.prompt=prompt;
        setup();
    }

    private void setup() {
        this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        
        labelPrompt = new JLabel(prompt);
        labelPrompt.setAlignmentX(Component.CENTER_ALIGNMENT);
        labelPrompt.setFont(new Font("Arial", Font.BOLD, 14)); // Changement de police pour Arial, gras et taille 14
        
        textFieldResponse = new JTextField(20);
        
        this.add(labelPrompt);
        this.add(textFieldResponse);   
    }
    
    public String getUserInput(){
        return textFieldResponse.getText().trim();
    }
    
    public void clear(){
        textFieldResponse.setText("");
    }
}

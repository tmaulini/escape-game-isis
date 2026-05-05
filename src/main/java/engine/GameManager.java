/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package engine;

import excepts.ScenarioInvalideException;
import java.io.File;
import model.Scenario;

public class GameManager {

    private String pseudo;
    private Scenario scenarioActuel;
    private File dossierScenario;

    public void chargerScenario(File dossier) throws Exception {
        // vérif si dossier valide
        if (!dossier.exists() || !dossier.isDirectory()) {
            throw new Exception("Le chemin sélectionné n'est pas un dossier valide.");
        }

        // vérif fichier manifest.json
        File manifest = new File(dossier, "manifest.json");
        if (!manifest.exists()) {
            throw new Exception("Fichier 'manifest.json' manquant dans : " + dossier.getName());
        }

        this.dossierScenario = dossier; // mémorisation chemin dossier scénario
        
        try { // on essaie de lire le scénario -> ScenarioLoader qui transforme le texte en objets Java (Puzzle, Scenario)
            this.scenarioActuel = ScenarioLoader.lireJson(manifest.getAbsolutePath());
        } catch (Exception e) { // si mauvaise syntaxe JSON -> ScenarioInvalideException
            throw new ScenarioInvalideException("Le fichier manifest.json est mal formé : " + e.getMessage());
        }
    }

    public void setPseudo(String pseudo) {
        this.pseudo = pseudo;
    }

    public String getPseudo() {
        return pseudo;
    }

    public Scenario getScenarioActuel() {
        return scenarioActuel;
    }

    public File getDossierScenario() {
        return dossierScenario;
    }
}

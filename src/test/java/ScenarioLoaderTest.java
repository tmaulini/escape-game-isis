/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author meriem selmi
 */
package engine;

import model.Scenario;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ScenarioLoaderTest {

    @Test
    public void testLireJsonFichierInexistant() {
        Scenario s = ScenarioLoader.lireJson("fichier_inexistant.json");
        assertNull(s);
    }
}
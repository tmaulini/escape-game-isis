/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author meriem selmi
 */
package engine;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class GameManagerTest {

    @Test
    public void testSetPseudo() {
        GameManager gm = new GameManager();
        gm.setPseudo("Thomas");

        assertEquals("Thomas", gm.getPseudo());
    }

    @Test
    public void testScenarioNullAuDepart() {
        GameManager gm = new GameManager();

        assertNull(gm.getScenarioActuel());
    }

    @Test
    public void testDossierScenarioNullAuDepart() {
        GameManager gm = new GameManager();

        assertNull(gm.getDossierScenario());
    }
}

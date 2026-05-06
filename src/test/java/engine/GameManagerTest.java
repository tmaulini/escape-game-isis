/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package engine;

import java.io.File;
import model.Scenario;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author Thomas Maulini
 */
public class GameManagerTest {
    
    public GameManagerTest() {
    }

    /**
     * Test of getPseudo method, of class GameManager.
     */
    @Test
    public void testScenarioNullAuDepart() {
        GameManager gm = new GameManager();

        assertNull(gm.getScenarioActuel());
    }

    /**
     * Test of getScenarioActuel method, of class GameManager.
     */
    @Test
    public void testDossierScenarioNullAuDepart() {
        GameManager gm = new GameManager();

        assertNull(gm.getDossierScenario());
    }
    
}

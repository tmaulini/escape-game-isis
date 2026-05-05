/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package model;

import java.util.HashMap;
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
public class ScenarioTest {
    
    public ScenarioTest() {
    }
    
    @Test
    public void testStart() {
        Scenario s = new Scenario();
        s.start = "p1";

        assertEquals("p1", s.start);
    }

    @Test
    public void testTitle() {
        Scenario s = new Scenario();
        s.title = "The abandoned hospital";

        assertEquals("The abandoned hospital", s.title);
    }

    @Test
    public void testAjouterPuzzle() {
        Scenario s = new Scenario();
        s.puzzles = new HashMap<>();
        Puzzle p = new Puzzle();
        s.puzzles.put("p1", p);

        assertEquals(p, s.puzzles.get("p1"));
    }

    @Test
    public void testPuzzleInexistant() {
        Scenario s = new Scenario();
        s.puzzles = new HashMap<>();

        assertNull(s.puzzles.get("p99"));
    }
    
}

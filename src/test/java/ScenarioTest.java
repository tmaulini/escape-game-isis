/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author meriem selmi
 */
package model;

import java.util.HashMap;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ScenarioTest {

    @Test
    public void testGetStartPuzzle() {
        Scenario s = new Scenario();
        s.start = "p1";

        Puzzle p = new Puzzle();
        p.id = "p1";
        s.puzzles.put("p1", p);

        assertEquals(p, s.getStartPuzzle());
    }

    @Test
    public void testGetPuzzleById() {
        Scenario s = new Scenario();

        Puzzle p = new Puzzle();
        p.id = "p2";
        s.puzzles.put("p2", p);

        assertEquals(p, s.getPuzzleById("p2"));
    }

    @Test
    public void testGetPuzzleByIdInexistant() {
        Scenario s = new Scenario();

        assertNull(s.getPuzzleById("p99"));
    }

    @Test
    public void testAddPuzzle() {
        Scenario s = new Scenario();

        Puzzle p = new Puzzle();
        p.id = "p3";
        s.addPuzzle(p);

        assertEquals(p, s.puzzles.get("p3"));
    }
}
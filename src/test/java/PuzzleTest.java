/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package model;

import java.util.HashMap;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PuzzleTest {

    @Test
    public void testResolveBonneReponse() {
        Puzzle p = new Puzzle();
        p.routes = new HashMap<>();
        p.routes.put("137", "p2");
        p.routes.put("*", "p3");

        assertEquals("p2", p.resolve("137"));
    }

    @Test
    public void testResolveMauvaiseReponse() {
        Puzzle p = new Puzzle();
        p.routes = new HashMap<>();
        p.routes.put("137", "p2");
        p.routes.put("*", "p3");

        assertEquals("p3", p.resolve("999"));
    }

    @Test
    public void testResolveSansRouteParDefaut() {
        Puzzle p = new Puzzle();
        p.routes = new HashMap<>();
        p.routes.put("oui", "p2");

        assertNull(p.resolve("non"));
    }
}

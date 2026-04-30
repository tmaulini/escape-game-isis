/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package engine;

import model.Puzzle;
import model.Scenario;
import java.io.*;
import java.util.*;

public class ScenarioLoader {

    public static Scenario lireJson(String chemin) {
        try {
            String json = new String(new java.io.FileInputStream(chemin).readAllBytes());
            Scenario scenario = new Scenario();
            scenario.title  = extraireValeur(json, "title");
            scenario.start  = extraireValeur(json, "start");
            scenario.puzzles = extrairePuzzles(json);
            return scenario;
        } catch (Exception e) {
            System.err.println("Erreur chargement : " + e.getMessage());
            return null;
        }
    }

    private static String extraireValeur(String json, String cle) {
        String search = "\"" + cle + "\"";
        int idx = json.indexOf(search);
        if (idx == -1) return null;
        int debut = json.indexOf('"', idx + search.length() + 1) + 1;
        int fin = json.indexOf('"', debut);
        return json.substring(debut, fin);
    }

    private static Map<String, Puzzle> extrairePuzzles(String json) {
        Map<String, Puzzle> puzzles = new LinkedHashMap<>();
        int pos = json.indexOf("\"puzzles\"");
        if (pos == -1) return puzzles;
        int debut = json.indexOf('{', pos) + 1;
        int fin = trouverFermeture(json, debut - 1);
        String bloc = json.substring(debut, fin);

        while (pos < bloc.length()) {
            int idDebut = bloc.indexOf('"', pos);
            if (idDebut == -1) break;
            int idFin = bloc.indexOf('"', idDebut + 1);
            String id = bloc.substring(idDebut + 1, idFin);
            pos = idFin + 1;
            int braceOpen = bloc.indexOf('{', pos);
            if (braceOpen == -1) break;
            int braceClose = trouverFermeture(bloc, braceOpen);
            String puzzleJson = bloc.substring(braceOpen, braceClose + 1);
            pos = braceClose + 1;
            Puzzle p = parsePuzzle(id, puzzleJson);
            puzzles.put(id, p);
        }
        return puzzles;
    }

    private static Puzzle parsePuzzle(String id, String json) {
        Puzzle p = new Puzzle();
        p.id     = id;
        p.type   = extraireValeur(json, "type");
        p.prompt = extraireValeur(json, "prompt");
        p.image  = extraireValeur(json, "image");
        p.routes = extraireRoutes(json);
        p.choices = extraireChoices(json);
        return p;
    }

    private static Map<String, String> extraireRoutes(String json) {
        Map<String, String> routes = new HashMap<>();
        int idx = json.indexOf("\"routes\"");
        if (idx == -1) return routes;
        int debut = json.indexOf('{', idx) + 1;
        int fin = trouverFermeture(json, debut - 1);
        String bloc = json.substring(debut, fin);
        int pos = 0;
        while (pos < bloc.length()) {
            int k1 = bloc.indexOf('"', pos); if (k1 == -1) break;
            int k2 = bloc.indexOf('"', k1 + 1); if (k2 == -1) break;
            int v1 = bloc.indexOf('"', bloc.indexOf(':', k2) + 1); if (v1 == -1) break;
            int v2 = bloc.indexOf('"', v1 + 1); if (v2 == -1) break;
            routes.put(bloc.substring(k1 + 1, k2), bloc.substring(v1 + 1, v2));
            pos = v2 + 1;
        }
        return routes;
    }

    private static List<String> extraireChoices(String json) {
        List<String> choices = new ArrayList<>();
        int idx = json.indexOf("\"choices\"");
        if (idx == -1) return choices;
        int debut = json.indexOf('[', idx) + 1;
        int fin = json.indexOf(']', debut);
        String bloc = json.substring(debut, fin);
        int pos = 0;
        while (pos < bloc.length()) {
            int s = bloc.indexOf('"', pos); if (s == -1) break;
            int e = bloc.indexOf('"', s + 1); if (e == -1) break;
            choices.add(bloc.substring(s + 1, e));
            pos = e + 1;
        }
        return choices;
    }

    private static int trouverFermeture(String s, int open) {
        int depth = 0;
        for (int i = open; i < s.length(); i++) {
            if (s.charAt(i) == '{') depth++;
            else if (s.charAt(i) == '}') { depth--; if (depth == 0) return i; }
        }
        return -1;
    }
}

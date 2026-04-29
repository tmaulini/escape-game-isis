package model;

import java.util.HashMap;
import java.util.Map;

public class Scenario {

    public String title;
    public String start;
    public Map<String, Puzzle> puzzles;

    public Scenario() {
        this.puzzles = new HashMap<>();
    }

    public Puzzle getStartPuzzle() {
        return puzzles.get(start);
    }

    public Puzzle getPuzzleById(String id) {
        return puzzles.get(id);
    }

    public void addPuzzle(Puzzle puzzle) {
        puzzles.put(puzzle.id, puzzle);
    }
}

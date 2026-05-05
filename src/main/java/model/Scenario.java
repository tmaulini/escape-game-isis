/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.io.Serializable;
import java.util.Map;

/**
 *
 * @author Safae Ahammad
 */
public class Scenario implements Serializable {

    private static final long serialVersionUID = 1L;

    public String schemaVersion;
    public String id;
    public String title;
    public String author;
    public String start;
    public Map<String, Puzzle> puzzles;

    public Scenario() {
    }
}
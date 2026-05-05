/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.util.List;
import java.util.Map;

/**
 *
 * @author Thomas Maulini
 */
public class Puzzle {
    private static final long serialVersionUID = 1L;
    
    public String type;
    public String prompt;
    public String image;
    public List<String> choices;
    public Map<String, String> routes;
}
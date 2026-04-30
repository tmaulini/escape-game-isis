/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.util.List;
import java.util.Map;

public class Puzzle {

    public static final String TYPE_TEXT    = "text";
    public static final String TYPE_QCM     = "qcm";
    public static final String TYPE_BOOLEAN = "boolean";

    public static final String DEST_WIN  = "end_win";
    public static final String DEST_LOSE = "end_loose";

    public String id;
    public String type;
    public String prompt;
    public String image;
    public List<String> choices;
    public Map<String, String> routes;

    public String resolve(String answer) {
        return routes.getOrDefault(answer, routes.get("*"));
    }
}

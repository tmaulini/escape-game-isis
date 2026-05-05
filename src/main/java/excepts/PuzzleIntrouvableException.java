/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Exception.java to edit this template
 */
package excepts;

/**
 *
 * @author Thomas Maulini
 */
public class PuzzleIntrouvableException extends Exception {

    /**
     * Creates a new instance of <code>PuzzleIntrouvableException</code> without
     * detail message.
     */
    public PuzzleIntrouvableException() {
    }

    /**
     * Constructs an instance of <code>PuzzleIntrouvableException</code> with
     * the specified detail message.
     *
     * @param msg the detail message.
     */
    public PuzzleIntrouvableException(String msg) {
        super(msg);
    }
}

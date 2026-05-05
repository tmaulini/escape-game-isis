/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Exception.java to edit this template
 */
package excepts;

/**
 *
 * @author Thomas Maulini
 */
public class PseudoInvalideException extends Exception {

    /**
     * Creates a new instance of <code>PseudoInvalideException</code> without
     * detail message.
     */
    public PseudoInvalideException() {
    }

    /**
     * Constructs an instance of <code>PseudoInvalideException</code> with the
     * specified detail message.
     *
     * @param msg the detail message.
     */
    public PseudoInvalideException(String msg) {
        super(msg);
    }
}

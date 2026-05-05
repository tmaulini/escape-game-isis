/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Exception.java to edit this template
 */
package excepts;

/**
 *
 * @author Thomas Maulini
 */
public class ScenarioInvalideException extends Exception {

    /**
     * Creates a new instance of <code>ScenarioInvalideException</code> without
     * detail message.
     */
    public ScenarioInvalideException() {
    }

    /**
     * Constructs an instance of <code>ScenarioInvalideException</code> with the
     * specified detail message.
     *
     * @param msg the detail message.
     */
    public ScenarioInvalideException(String msg) {
        super(msg);
    }
}

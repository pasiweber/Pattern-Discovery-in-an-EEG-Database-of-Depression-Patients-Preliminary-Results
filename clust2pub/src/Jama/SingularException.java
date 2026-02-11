/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package Jama;

/**
 *
 * @author zherdin
 */
public class SingularException extends RuntimeException {
    public SingularException(String s) {
        super(s);
    }
    
    public SingularException() {
        super();
    }

}

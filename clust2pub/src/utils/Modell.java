/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package utils;

import java.util.Vector;

public class Modell {

    public static int n = 0;
    public Vector<Double> modell;
    public double error;
    public double gena = 1000;

    public String toString(int modNum) {        
        String rez = (modNum+1) +": ";        
        for (int ii = 0; ii < modell.size(); ii++) {
            Double double1 = modell.elementAt(ii);
            if (double1 == 0.0) {
                continue;
            }

            int i = ii + 1;

            int ddd = (int) (gena * double1);
            double double2 = ddd / gena;
            
            if (modNum > ii) {
                rez += double2 + "*" + (i) + " ";
            } else {
                rez += double2 + "*" +(i + 1) + " ";
            }
                        
        }
        return rez;
    }
}

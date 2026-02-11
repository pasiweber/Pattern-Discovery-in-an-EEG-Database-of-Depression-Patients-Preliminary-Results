/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package clust;

import java.io.FileNotFoundException;

/**
 *
 * @author zherdin
 */
public class objVsTime {
    public static void main(String[] args) throws FileNotFoundException {
        String[] pars = new String[2];
        for(int i=10; i<701; i+=50) {
            String filenameIn = "/root/obj/kunstdata6x"+i+"x2048x12";            
            String filenameOut = "/root/obj/kunstdata6x"+i+"x2048x12.time.txt";
            pars[0] = filenameIn;
            pars[1] = filenameOut;
            Main.main(pars);
            if(i==10) {
                i = 0;
            }
        }
    }

}

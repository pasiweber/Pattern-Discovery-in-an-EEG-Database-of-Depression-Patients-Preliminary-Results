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
public class lengthVsTime {
    public static void main(String[] args) throws FileNotFoundException {
        String[] pars = new String[2];        
        for(int i=100; i<4001; i+=100) {        
            String filenameIn = "/root/length/kunstdata6x20x"+(i)+"x12";            
            String filenameOut = "/root/length/kunstdata6x20x"+(i)+"x12.time.txt";
            pars[0] = filenameIn;
            pars[1] = filenameOut;
            Main.main(pars);
            if(i==10) {
                i = 0;
            }
        }
    }
}

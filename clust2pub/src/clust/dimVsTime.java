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
public class dimVsTime {
    public static void main(String[] args) throws FileNotFoundException {
        String[] pars = new String[2];
        for(int i=4; i<81; i+=2) {
            String filenameIn = "/root/dim/kunstdata7x20x2048x"+i;            
            String filenameOut = "/root/dim/kunstdata7x20x2048x"+i+".time.txt";
            pars[0] = filenameIn;
            pars[1] = filenameOut;
            Main.main(pars);
        }
    }

}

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
public class rauschDimQu {
    public static void main(String[] args) throws FileNotFoundException {
        String[] pars = new String[2];
        for(int i=12; i<30; i+=1) {
            String filenameIn = "/root/noiseInDims/kunstdata6x20x2048x"+i;            
            String filenameOut = "/root/noiseDim3.f/kunstdata6x20x2048x"+i+"f.txt";
            pars[0] = filenameIn;
            pars[1] = filenameOut;
            Main.main(pars);
        }
    }

}

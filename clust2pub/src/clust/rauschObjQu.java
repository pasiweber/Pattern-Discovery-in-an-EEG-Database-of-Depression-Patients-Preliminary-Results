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
public class rauschObjQu {
    public static void main(String[] args) throws FileNotFoundException {
        String[] pars = new String[2];
        for(int i=0; i<530; i+=20) {            
            String filenameIn = "/root/noiseInCluster/kunstdata6x20x2048x12+"+i;            
            String filenameOut = "/shome/zherdin/Documents/rez/clustering/noiseVSqInClust3.f/kunstdata6x20x2048x12+"+i;
            pars[0] = filenameIn;
            pars[1] = filenameOut;
            Main.main(pars);
        }
    }

}

/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package clust;

import ModelBilder.MultivarSD;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintStream;
import java.util.Arrays;
import java.util.Date;
import java.util.Random;
import java.util.Vector;

public class Main {
    
    /*
     * false -  for model-based clustering
     * 
     * true - for statitical features clustering (all files- and foldnames are extended with ".f")
     * 
     * 
     */ 
    public static boolean features = true;
    

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws FileNotFoundException {
        Date start = new Date();

        String[] dirs = {          
            "/root/kunstdata",
        };
        PrintStream myout = System.out;
        if(args.length == 2) {
            dirs[0] = args[0];
            if (features) {
                myout = new PrintStream(args[1]+".f");
            } else {
                myout = new PrintStream(args[1]);
            }
        }

        if (features) {
            for (int i = 0; i < dirs.length; i++) {
                dirs[i] = dirs[i].concat(".f");
            }
        }
        
        int clNum =7;
        
        Vector<MultivarSD> ggg = new Vector<MultivarSD>();
        for (String weg : dirs) {
            
            File dir = new File(weg);
            File[] grpA = dir.listFiles();
            Arrays.sort(grpA);            
            for (int i = grpA.length - 1; i >= 0; i--) {
                File s = grpA[i];
                ggg.add(new MultivarSD(s.getPath()));            
            }
        }

        double minErr = Double.MAX_VALUE;
        String bestCl = "..--~~***~~--..";

        for (long rdseed = 0; rdseed < 1000; rdseed += 10) {
            Vector<Vector<MultivarSD>> init = new Vector<Vector<MultivarSD>>();
            Vector<MultivarSD> gg = new Vector<MultivarSD>(ggg);            
            Random rd = new Random(rdseed);
            for (int i = 0; i < clNum; i++) {
                init.add(new Vector<MultivarSD>());
            }
            int ln = 0;
            while (gg.size() > 0) {
                int n = gg.size();
                MultivarSD s = gg.remove(rd.nextInt(n));
                init.get(ln % clNum).add(s);
                ln++;
            }
                        
            clustering cl;
            if (features) {                
                cl = new clusteringEukl(init);
            } else {
                cl = new clusteringMod(init);
            }
            for (int i = 0; i < 75; i++) {
                if (features) {
                    //cl.stepWithUpdate();
                    cl.step();
                } else {
                    //cl.stepWithUpdate();
                    cl.step();
                }
                if (!cl.isChanged()) {
                    break;
                }
                System.out.println("Step#:" + (i + 1));
                System.out.println(cl);
            }
            double err = cl.error();
            if (minErr > err) {
                minErr = err;
                bestCl = cl.toString();
            }
        }
        Date stop = new Date();
        long time = stop.getTime() - start.getTime() - Diff.diffTime;
        myout.println("Time: " + time + "\nBest Clustering:\n" + bestCl);
    }
}

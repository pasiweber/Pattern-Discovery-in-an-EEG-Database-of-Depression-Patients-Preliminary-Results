/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package clust;

import ModelBilder.MultivarSD;
import java.util.Vector;


public abstract class clustering {

    protected Vector<Vector<MultivarSD>> initBelegung;
    protected Vector<Vector<MultivarSD>> clusters;
    protected Vector<Vector<MultivarSD>> clustersOld;    
    protected int k;    

    public abstract void step();
    public abstract void stepWithUpdate();
    public boolean isChanged() {
        for (int i = 0; i < k; i++) {
            for (int j = 0; j < clusters.get(i).size(); j++) {
                MultivarSD fn1 = clusters.get(i).get(j);
                if (!clustersOld.get(i).contains(fn1)) {
                    return true;
                }
            }
        }

        return false;
    }

    public void printClustering() {
        System.out.print(this);
    }


    
    public String toString() {
        String rez = "";
        for (int i = 0; i < k; i++) {
            rez += ("Cl#:" + i + "\n");
            for (int j = 0; j < clusters.get(i).size(); j++) {
                rez += (clusters.get(i).get(j) + "\n");
            }
        }
        return rez;
    }

    public abstract double error();
}

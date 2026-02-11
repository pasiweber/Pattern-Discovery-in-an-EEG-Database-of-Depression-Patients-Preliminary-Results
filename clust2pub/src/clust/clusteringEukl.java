/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package clust;

import ModelBilder.MultivarSD;
import java.util.Vector;


public class clusteringEukl extends clustering {

    protected Vector<Vector<Double>> klMods;

    public clusteringEukl(Vector<Vector<MultivarSD>> initBelegung) {
        this.initBelegung = initBelegung;
        k = initBelegung.size();
        clusters = new Vector<Vector<MultivarSD>>();       
        for (int i = 0; i < k; i++) {
            Vector<MultivarSD> tmp = new Vector<MultivarSD>();
            tmp.addAll(initBelegung.get(i));
            clusters.add(i, tmp);
        }
    }

    public void stepWithUpdate() {
       
        clustersOld = new Vector<Vector<MultivarSD>>();
        Vector<Vector<MultivarSD>> clustersNew = new Vector<Vector<MultivarSD>>();
        for (int i = 0; i < k; i++) {
            Vector<MultivarSD> tmp1 = new Vector<MultivarSD>();
            Vector<MultivarSD> tmp2 = new Vector<MultivarSD>();
            tmp1.addAll(clusters.get(i));
            tmp2.addAll(clusters.get(i));
            clustersOld.add(i, tmp1);
            clustersNew.add(i, tmp2);
        }

        klMods = new Vector<Vector<Double>>();
        for (int i = 0; i < k; i++) {
            Vector<Double> ml = Naiv.mittelPunkt(clusters.get(i));
            klMods.add(i, ml);
        }

        for (int i = 0; i < k; i++) {
            for (int j = 0; j < clusters.get(i).size(); j++) {
                MultivarSD objName = clusters.get(i).get(j);
                int ind = 0;
                double err = Double.MAX_VALUE;
                for (int klN = 0; klN < k; klN++) {
                    double tmp = Double.MAX_VALUE;
                    if (clusters.get(klN).size() != 0) {
                        tmp = Naiv.dist(klMods.get(klN), objName);
                    }                    
                    if (tmp < err) {
                        err = tmp;
                        ind = klN;
                    }
                }
                clustersNew.get(i).remove(objName);
                clustersNew.get(ind).add(objName);
                
                Vector<Double> newCentroid = Naiv.mittelPunkt(clustersNew.get(ind));
                klMods.set(ind, newCentroid);
                newCentroid = Naiv.mittelPunkt(clustersNew.get(i));
                klMods.set(i, newCentroid);
            }
        }
        clusters = clustersNew;
    }

    public void step() {
        
        clustersOld = new Vector<Vector<MultivarSD>>();
        Vector<Vector<MultivarSD>> clustersNew = new Vector<Vector<MultivarSD>>();
        for (int i = 0; i < k; i++) {
            clustersNew.add(new Vector<MultivarSD>());
            Vector<MultivarSD> tmp = new Vector<MultivarSD>();
            tmp.addAll(clusters.get(i));
            clustersOld.add(i, tmp);
        }

        klMods = new Vector<Vector<Double>>();
        for (int i = 0; i < k; i++) {
            Vector<Double> ml = Naiv.mittelPunkt(clusters.get(i));
            klMods.add(i, ml);
        }

        for (int i = 0; i < k; i++) {
            for (int j = 0; j < clusters.get(i).size(); j++) {
                MultivarSD objName = clusters.get(i).get(j);
                int ind = 0;
                double err = Double.MAX_VALUE;
                for (int klN = 0; klN < k; klN++) {
                    double tmp = Double.MAX_VALUE;
                    if (clusters.get(klN).size() != 0) {
                        tmp = Naiv.dist(klMods.get(klN), objName);
                    }
                    if (tmp < err) {
                        err = tmp;
                        ind = klN;
                    }
                }
                clustersNew.get(ind).add(objName);
            }
        }
        clusters = clustersNew;

    }

    public double error() {
        double rez = 0;

        for (int i = 0; i < k; i++) {
            for (int j = 0; j < clusters.get(i).size(); j++) {
                MultivarSD objName = clusters.get(i).get(j);
                rez += Naiv.dist(klMods.get(i), objName);
            }
        }

        return rez;
    }
}

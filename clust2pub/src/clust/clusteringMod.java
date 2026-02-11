/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package clust;

import ModelBilder.ICmodelBild;
import ModelBilder.ModelBilder;
import ModelBilder.MultivarSD;
import java.util.Vector;
import utils.CPoint;
import utils.Modell;


public class clusteringMod extends clustering {

    protected Vector<Vector<Modell>> klMods;
    protected Vector<CPoint> relMod;
    
    
    public clusteringMod(Vector<Vector<MultivarSD>> initBelegung) {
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

        klMods = new Vector<Vector<Modell>>();
        for (int i = 0; i < k; i++) {
            Vector<Modell> ml = ModelBilder.ModellBildung(clusters.get(i), false);
            klMods.add(i, ml);
        }
        
        relMod = Diff.diff(klMods, clusters);
        for (int i = 0; i < k; i++) {
            for (int j = 0; j < clusters.get(i).size(); j++) {
                MultivarSD objName = clusters.get(i).get(j);
                int ind = 0;
                double err = Double.MAX_VALUE;
                for (int klN = 0; klN < k; klN++) {
                    double tmp = Double.MAX_VALUE;
                    if (clusters.get(klN).size() != 0) {                        
                        tmp = ICmodelBild.Error(klMods.get(klN), objName, relMod);
                    }
                    if (tmp < err) {
                        err = tmp;
                        ind = klN;
                    }
                }
                clustersNew.get(i).remove(objName);
                clustersNew.get(ind).add(objName);

                Vector<Modell> ml = ModelBilder.ModellBildung(clusters.get(ind), false);
                klMods.set(ind, ml);
                ml = ModelBilder.ModellBildung(clusters.get(i), false);
                klMods.set(i, ml);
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

        klMods = new Vector<Vector<Modell>>();
        for (int i = 0; i < k; i++) {
            if (clusters.get(i).size() > 0) {
                Vector<Modell> ml = ModelBilder.ModellBildung(clusters.get(i), false);
                klMods.add(i, ml);
            } else {
                klMods.add(i, null);
            }
        }        
        relMod = Diff.diff(klMods, clusters);
        for (int i = 0; i < k; i++) {
            for (int j = 0; j < clusters.get(i).size(); j++) {
                MultivarSD objName = clusters.get(i).get(j);
                int ind = 0;
                double err = Double.MAX_VALUE;
                for (int klN = 0; klN < k; klN++) {
                    double tmp = Double.MAX_VALUE;
                    if (clusters.get(klN).size() != 0) {
                        tmp = ICmodelBild.Error(klMods.get(klN), objName, relMod);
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
                rez += ICmodelBild.Error(klMods.get(i), objName, relMod);
            }
        }
        return rez;
    }
}



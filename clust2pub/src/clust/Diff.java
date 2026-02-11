/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package clust;

import ModelBilder.MultivarSD;
import java.util.Date;
import java.util.Vector;
import utils.CPoint;
import utils.Modell;

public class Diff {

    public static long diffTime = 0;    
    public static int inpNum = Integer.MAX_VALUE;


    public static Vector<CPoint> diff(Vector<Vector<Modell>> mods, Vector<Vector<MultivarSD>> trSet) {
        Date start = new Date();
        Vector<CPoint> rel = new Vector<CPoint>();
        int n = -1;
        for (int i = 0; i < mods.size(); i++) {
            if (mods.get(i) != null) {
                n = mods.get(i).size();
                break;
            }
        }
        for (int i = 0; i < n; i++) {
            rel.add(new CPoint(i, i, i, 1.0));
        }
        Date stop = new Date();
        diffTime += stop.getTime() - start.getTime();
        return rel;
    }

}

/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package clust;

import ModelBilder.MultivarSD;
import java.util.Vector;


public class Naiv {

    public static Vector<Double> mittelPunkt(Vector<MultivarSD> vs) {

        if (vs.size() == 0) {
            return null;
        }
        Vector<Vector<Double>> tmp = vs.get(0).getData();
        Vector<Double> data = lin(tmp);
        tmp = null;
        for (int j = 1; j < vs.size(); j++) {
            MultivarSD msd = vs.get(j);
            Vector<Vector<Double>> DATA = msd.getData();
            Vector<Double> vd = lin(DATA);            
            for (int i = 0; i < data.size(); i++) {
                double r = data.get(i);
                double d = 0;
                try {
                    d = vd.get(i);
                } catch (ArrayIndexOutOfBoundsException e) {
                }
                r += d;
                data.set(i, r);
            }
        }
        for (int i = 0; i < data.size(); i++) {
            double r = data.get(i);
            r /= vs.size();
            data.set(i, r);
        }
        return data;
    }

    public static Vector<Double> lin(Vector<Vector<Double>> vvd) {
        Vector<Double> rez = new Vector<Double>();
        for (int i = 0; i < vvd.size(); i++) {
            for (int j = 0; j < vvd.get(i).size(); j++) {
                double tmp = vvd.get(i).get(j);
                rez.add(tmp);
            }
        }
        return rez;
    }

    public static double dist(Vector<Double> d1, Vector<Double> d2) {
        double rez = 0;
        int laenge = Math.max(d1.size(), d2.size());

        for (int i = 0; i < laenge; i++) {
            double tmp1 = 0;
            double tmp2 = 0;
            try {
                tmp1 = d1.get(i);
            } catch (ArrayIndexOutOfBoundsException e) {
            }
            try {
                tmp2 = d2.get(i);
            } catch (ArrayIndexOutOfBoundsException e) {
            }
            rez += (tmp1 - tmp2) * (tmp1 - tmp2);
        }

        return rez;
    }

    public static double dist(Vector<Double> d1, MultivarSD d2) {
        Vector<MultivarSD> testObj = new Vector<MultivarSD>();
        testObj.add(d2);
        Vector<Double> test = mittelPunkt(testObj);
        return dist(d1, test);

    }

    public static int test(Vector<Vector<Double>> mps, Vector<MultivarSD> objs, int rcl) {
        int rez = 0;
        int n = mps.size();
        for (MultivarSD msd : objs) {
            Vector<MultivarSD> testObj = new Vector<MultivarSD>();
            testObj.add(msd);
            Vector<Double> test = mittelPunkt(testObj);
            double[] dists = new double[n];
            for (int i = 0; i < n; i++) {
                dists[i] = dist(mps.get(i), test);
            }
            int minIdx = 0;
            for (int i = 1; i < n; i++) {
                if (dists[i] < dists[minIdx]) {
                    minIdx = i;
                }
            }            
            if (!(minIdx == rcl)) {
                rez++;
            }
        }
        return rez;
    }

    public static int testNN(Vector<Vector<MultivarSD>> cls, Vector<MultivarSD> objs, int rcl) {
        int rez = 0;
        int n = cls.size();
        Vector<Vector<Vector<Double>>> objsInClassen = new Vector<Vector<Vector<Double>>>();        
        for (int i = 0; i < n; i++) {
            Vector<Vector<Double>> clI = new Vector<Vector<Double>>();
            for (MultivarSD filename : cls.get(i)) {
                Vector<MultivarSD> Obj = new Vector<MultivarSD>();
                Obj.add(filename);
                Vector<Double> tmp = mittelPunkt(Obj);
                clI.add(tmp);
            }
            objsInClassen.add(clI);
        }

        
        for (MultivarSD msd : objs) {
            Vector<MultivarSD> testObj = new Vector<MultivarSD>();
            testObj.add(msd);
            Vector<Double> test = mittelPunkt(testObj);
          
            
            double[] dists = new double[n];
            for (int i = 0; i < n; i++) {
                dists[i] = minDist(test, objsInClassen.get(i));
            }
            int minIdx = 0;
            for (int i = 1; i < n; i++) {
                if (dists[i] < dists[minIdx]) {
                    minIdx = i;
                }
            }            
            if (!(minIdx == rcl)) {
                rez++;
            }
                        
        }

        return rez;
    }

    public static double minDist(Vector<Double> obj, Vector<Vector<Double>> data) {
        double rez = Double.MAX_VALUE;
        for (Vector<Double> vd : data) {
            double tmp = dist(vd, obj);
            if (tmp < rez) {
                rez = tmp;
            }
        }

        return rez;
    }
}

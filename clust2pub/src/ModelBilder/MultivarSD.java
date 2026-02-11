/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package ModelBilder;

import Jama.Matrix;
import java.util.Vector;
import utils.DataReader;

/**
 *
 * @author zherdin
 */
public class MultivarSD {

    private String name;
    private Vector<Vector<Double>> data;
    private Matrix compData;
    private Matrix compDiffData;
    private Matrix qudrs;
    private Matrix diffQudrs;
    private int n;
    private int m;
    public MultivarSD(String DateiName) {
        //System.out.println(DateiName);
        name = DateiName;
        //////////////////////////////////////
        DataReader dr = new DataReader(DateiName);
        data = dr.getData();
        //Vector<Vector<Double>>  data = dr.getData()        
        //////////////////////////////////////
        m = data.size();
        n = data.get(0).size();
        
        Matrix diff = new Matrix(m, n);
        for (int i = 0; i < m; i++) {
            for (int l = 0; l < n -1; l++) {
                diff.set(i, l, data.get(i).get(l+1) - data.get(i).get(l));
            }
            diff.set(i, n-1, diff.get(i, 0));
        }
        
        
        double[][] cdd = new double[m][m];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < m; j++) {                
                double tmp2 = 0;
                for (int l = 0; l < n; l++) {
                    tmp2 += diff.get(i, l) * data.get(j).get(l);
                }
                cdd[i][j] = tmp2;           
            }
        }
        compDiffData = new Matrix(cdd);
            
        
        double[][] cd = new double[m][m];        
        for (int i = 0; i < m; i++) {
            for (int j = i; j < m; j++) {
                double tmp = 0;                
                for (int l = 0; l < n; l++) {
                    tmp += data.get(i).get(l) * data.get(j).get(l);
                }
                cd[i][j] = tmp;
                cd[j][i] = tmp;                
            }
        }
        compData = new Matrix(cd);
        //////////////////////////////////////
        qudrs = new Matrix(m,1);
        for (int i = 0; i < m; i++) {
            for (int l = 0; l < n; l++) {
                double tmp = data.get(i).get(l);
                tmp *= tmp;
                tmp += qudrs.get(i, 0);
                qudrs.set(i, 0, tmp);
            }            
        }
        
        
        diffQudrs = new Matrix(m,1);
        for (int i = 0; i < m; i++) {
            for (int l = 0; l < n; l++) {
                double tmp = diff.get(i,l);
                tmp *= tmp;
                tmp += diffQudrs.get(i, 0);
                diffQudrs.set(i, 0, tmp);
            }            
        }
        /////////////!!!!!!!!!!!!!!////////////////
        if(!clust.Main.features) {
            data = null;
        }
    }

    public String getName() {
        return name;
    }

    public Vector<Vector<Double>> getData() {
        return data;
    }

    public Matrix getCD() {
        return compData;
    }
    
    public Matrix getQu() {
        return qudrs;
    }
    
    public double getQu(int i) {
        return qudrs.get(i,0);
    }
    
    public int getLength() {
        return n;
    }
    
    public int getDim() {
        return m;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj.getClass() != this.getClass()) {
            return false;
        }
        return name.equalsIgnoreCase(((MultivarSD) obj).getName());
    }

    @Override
    public String toString() {
        return name;
    }
}

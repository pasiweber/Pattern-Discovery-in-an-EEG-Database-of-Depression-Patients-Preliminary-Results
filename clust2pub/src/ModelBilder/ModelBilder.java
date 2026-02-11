/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package ModelBilder;

import java.util.Vector;
import Jama.Matrix;
import utils.Modell;


public class ModelBilder {    

    public static Modell modellBild(Vector<MultivarSD> dataComp, int outputsNum, Matrix accu, Matrix YtYs) {
        
        return ICmodelBild.modellBildStepwise(dataComp, outputsNum, accu,  YtYs);    
    }


    public static Matrix konko(Matrix... M) {
        int n = 0;
        for (Matrix m : M) {
            n += m.getColumnDimension();
        }

        Matrix rez = new Matrix(M[0].getRowDimension(), n);

        for (int i = 0, nrSt = 0; i < M.length; i++) {
            for (int k = 0; k < M[i].getColumnDimension(); k++, nrSt++) {
                for (int j = 0; j < M[i].getRowDimension(); j++) {
                    rez.set(j, nrSt, M[i].get(j, k));
                }

            }
        }
        return rez;
    }

    public static Vector<Vector<Double>> matrix2vector(Matrix x) {

        Vector<Vector<Double>> rez = new Vector<Vector<Double>>();
        for (int i = 0; i <
                x.getColumnDimension(); i++) {
            Vector<Double> tmp = new Vector<Double>();
            for (int j = 0; j <
                    x.getRowDimension(); j++) {
                tmp.add(x.get(j, i));
            }

            rez.add(tmp);
        }

        return rez;
    }

    public static Vector<Double> matrix12vector(Matrix x) {

        Vector<Double> rez = new Vector<Double>();
        for (int j = 0; j <
                x.getRowDimension(); j++) {
            rez.add(x.get(j, 0));
        }

        return rez;
    }

    public static Matrix vector2matrix(
            Vector<Vector<Double>> x) {
        Matrix rez = new Matrix(x.get(0).size(), x.size());
        for (int i = 0; i <
                x.size(); i++) {
            for (int j = 0; j <
                    x.get(i).size(); j++) {
                rez.set(j, i, x.get(i).get(j));
            }

        }

        return rez;
    }

    public static Matrix vector12matrix(
            Vector<Double> x) {
        Matrix rez = new Matrix(x.size(), 1);
        for (int i = 0; i <
                x.size(); i++) {
            rez.set(i, 0, x.get(i));
        }

        return rez;
    }

   
    public static Vector<Modell> ModellBildung(Vector<MultivarSD> objs, boolean specMod) {

        int m = objs.get(0).getDim();
        Matrix accu = new Matrix(m, m);
        Matrix YtYs = new Matrix(m, 1);;
        for (MultivarSD msd : objs) {
            accu.plusEquals(msd.getCD());
            YtYs.plusEquals(msd.getQu());
        }

        Vector<Modell> rez = new Vector<Modell>();
        for (int i = 0; i < m; i++) {
            Modell modell;

            if (!specMod) {
                modell = modellBild(objs, i, accu, YtYs);
            } else {
                throw new RuntimeException("not implement!");
            }
            rez.add(modell);
        }

        return rez;
    }

    public static Vector<Vector<Double>> funktionInsert(Vector<Vector<Double>> inputs) {
        Vector<Vector<Double>> tmp = new Vector<Vector<Double>>();
        for (Vector<Double> vd : inputs) {
            tmp.add(vd);        
        }

        return tmp;
    }

}

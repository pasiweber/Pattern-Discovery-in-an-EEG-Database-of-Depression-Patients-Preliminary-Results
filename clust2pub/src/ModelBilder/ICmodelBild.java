/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package ModelBilder;

import Jama.Matrix;
import Jama.SingularException;
import java.util.Arrays;
import java.util.Vector;
import utils.CPoint;
import utils.Modell;


public class ICmodelBild {

    public static double[] errorsInModels;
    
    public static Modell modellBildStepwise(Vector<MultivarSD> dataComp, int outputsNum, Matrix accu, Matrix YtYs) {
        int m = dataComp.get(0).getDim();
        int n = 0;
        for (MultivarSD msd : dataComp) {
            n += msd.getLength();
        }
        Vector<Integer> outNrVec = new Vector<Integer>();
        outNrVec.add(outputsNum);

        Vector<Integer> relInp = new Vector<Integer>();
        double IC = Double.MAX_VALUE;
        Matrix betae = null;
        do {
            double ICold = IC;
            int newRI = -1;
            boolean plusMinus = true;
            for (int i = 0; i < m; i++) {
                if (i == outputsNum) {
                    continue;
                }

                Vector<Integer> tmpInp = new Vector<Integer>(relInp);
                if (relInp.contains(new Integer(i))) {
                    if (relInp.size() < 3) {
                        continue;
                    }
                    tmpInp.remove(new Integer(i));
                } else {
                    tmpInp.add(new Integer(i));
                }
                Matrix beta = null;
                try {               
                    beta = MdKQ(tmpInp, outputsNum, accu);
                } catch (SingularException singular) {
                    continue;
                }
                double ic = BIC(outputsNum, tmpInp, beta, n, accu, YtYs);
                if (ic < IC) {
                    IC = ic;
                    newRI = i;
                    betae = beta;
                    plusMinus = !relInp.contains(new Integer(i));
                }
            }
            if (IC == ICold) {
                break;
            }
            if (plusMinus) {
                relInp.add(new Integer(newRI));
            } else {
                relInp.remove(new Integer(newRI));
            }
        } while (true);

        Matrix betaREZ = new Matrix(m - 1, 1);
        int b1i = 0;
        for (int i = 0; i < m; i++) {
            if (i == outputsNum) {
                continue;
            }
            int ii = i < outputsNum ? i : i - 1;

            if (relInp.contains(i)) {
                betaREZ.set(ii, 0, betae.get(b1i++, 0));
            } else {
                betaREZ.set(ii, 0, 0.0);
            }
        }

        double err = Math.sqrt(error(outputsNum, relInp, betae, accu, YtYs)) / n;
        Modell mod = new Modell();
        mod.modell = ModelBilder.matrix12vector(betaREZ);
        mod.error = err;
        return mod;
    }

    private static Matrix MdKQ(Vector<Integer> relInp, int outputNum, Matrix accu) {

        int[] a = new int[relInp.size()];
        for (int i = 0; i < relInp.size(); i++) {
            a[i] = relInp.get(i);
        }
        Arrays.sort(a);

        Matrix XtX = accu.getMatrix(a, a);
        Matrix XtY = accu.getMatrix(a, outputNum, outputNum);
        Matrix beta = XtX.inverse().times(XtY);

        return beta;
    }

    public static double sigmaML2(int outputNum, Vector<Integer> relInp, Matrix beta, int n, Matrix accu, Matrix YtYs) {

        double rez = error(outputNum, relInp, beta, accu, YtYs);
        rez = rez / n;
        return rez;
    }

    public static double L(int n, double sigmaML2) {
        double rez = (n / 2.0) * Math.log(2 * Math.PI);
        rez += (n / 2.0);
        rez += (n / 2.0) * Math.log(sigmaML2);
        return -rez;
    }

    public static double AIC(int outputNum, Vector<Integer> relInp, Matrix beta, int n, Matrix accu, Matrix YtYs) {
        double dimBeta = beta.getRowDimension();
        double sigmaML2 = sigmaML2(outputNum, relInp, beta, n, accu, YtYs);
        double L = L(n, sigmaML2);
        double rez = -2 * L + 2 * (dimBeta + 1.0);
        return rez;
    }

    public static double BIC(int outputNum, Vector<Integer> relInp, Matrix beta, int n, Matrix accu, Matrix YtYs) {
        double dimBeta = beta.getRowDimension();
        double sigmaML2 = sigmaML2(outputNum, relInp, beta, n, accu, YtYs);
        double L = L(n, sigmaML2);
        double rez = -2 * L + Math.log(n) * (dimBeta + 1.0);
        return rez;
    }

    public static double error(int outputNum, Vector<Integer> relInp, Matrix beta, Matrix accu, Matrix YtYs) {
        double YtY = YtYs.get(outputNum, 0);
        int[] a = new int[relInp.size()];
        for (int i = 0; i < relInp.size(); i++) {
            a[i] = relInp.get(i);
        }
        Arrays.sort(a);

        Matrix XtX = accu.getMatrix(a, a);
        Matrix XtY = accu.getMatrix(a, outputNum, outputNum);

        Matrix YtXbeta = XtY.transpose().times(beta);
        Matrix betatXtY = beta.transpose().times(XtY);
        Matrix betatXtXbeta = beta.transpose().times(XtX).times(beta);

        double rez = YtY - YtXbeta.get(0, 0) - betatXtY.get(0, 0) + betatXtXbeta.get(0, 0);
        return rez;
    }

    public static double Error(Vector<Modell> Mods, MultivarSD msd, Vector<CPoint> relMod) {

        double rez = 0;
        Vector<Integer> relInp = new Vector<Integer>();
        for (int j = 0; j < msd.getCD().getRowDimension(); j++) {
            relInp.add(new Integer(j));
        }
        errorsInModels = new double[Mods.size()];
        for (CPoint cp : relMod) {
            int i = cp.x;
            double modrez = 0;
            relInp.remove(new Integer(i));
            Matrix beta = ModelBilder.vector12matrix(Mods.get(i).modell);
            modrez = error(i, relInp, beta, msd.getCD(), msd.getQu());
            relInp.add(new Integer(i));
            errorsInModels[i] = modrez;
            rez += modrez;

        }

        return Math.sqrt(rez) / Mods.size();
    }
}

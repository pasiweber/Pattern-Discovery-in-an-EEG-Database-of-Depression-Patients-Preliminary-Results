/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package utils;

import ModelBilder.ICmodelBild;
import ModelBilder.MultivarSD;
import java.util.Vector;


public class Test {


    public static double[] errorsInModels;

    public static int test4(Vector<Vector<Modell>> mods, Vector<MultivarSD> objs, int claNr, Vector<CPoint> relMod) {
        int rez = 0;
        if (errorsInModels == null) {
            errorsInModels = new double[mods.get(0).size()];
        }

        for (MultivarSD test : objs) {            
            double errors[] = new double[mods.size()];
            for (int i = 0; i < mods.size(); i++) {                
                errors[i] = ICmodelBild.Error(mods.get(i), test, relMod);

                double signum = (i == claNr) ? -1 : 1;
                for (int j = 0; j < errorsInModels.length; j++) {
                    errorsInModels[j] += signum * (ICmodelBild.errorsInModels[j] / 1); 
                }
            }
            
            int minIndx = 0;
            for (int i = 0; i < errors.length; i++) {
                if (errors[i] < errors[minIndx]) {
                    minIndx = i;
                }
            }            
            double errInR = errors[claNr];
            double errInF = errors[(claNr +1) % 2];
            System.out.println(test + " ==>" + (claNr == minIndx) + "  " +(errInR  -errInF ) +  "  " + errInR + "  " +errInF);
            if (claNr != minIndx) {
                rez++;
            }
        }
        return rez;
    }
}

/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package interpret;

import ModelBilder.ModelBilder;
import ModelBilder.MultivarSD;
import clust.Diff;
import java.util.Arrays;
import java.util.Vector;
import utils.CPoint;
import utils.Modell;
import utils.Test;

public class classLOO {

    public static long seed = 13;
    public static void main(String args[]) {       
        int objAnz = 0;

        /*
        String[][] objs = {{
        "/root/Alc/dataEEG0.txt",
        "/root/Alc/dataEEG1.txt",
        "/root/Alc/dataEEG2.txt",
        "/root/Alc/dataEEG3.txt",
        "/root/Alc/dataEEG4.txt",
        "/root/Alc/dataEEG5.txt",
        "/root/Alc/dataEEG6.txt",
        "/root/Alc/dataEEG7.txt",
        "/root/Alc/dataEEG8.txt",
        "/root/Alc/dataEEG9.txt",
        },
        {
        "/root/Con/dataEEG0.txt",
        "/root/Con/dataEEG1.txt",
        "/root/Con/dataEEG2.txt",
        "/root/Con/dataEEG3.txt",
        "/root/Con/dataEEG4.txt",
        "/root/Con/dataEEG5.txt",
        "/root/Con/dataEEG6.txt",
        "/root/Con/dataEEG7.txt",
        "/root/Con/dataEEG8.txt",
        "/root/Con/dataEEG9.txt",
        },
        };
         * */

        String[][] objs = {
            {
                "/root/pat/subj17.mat.txt",
                "/root/pat/subj15.mat.txt",
                "/root/pat/subj05.mat.txt",
                "/root/control/subj08.mat.txt",
                "/root/pat/subj09.mat.txt",
                "/root/control/subj11.mat.txt",
                "/root/pat/subj04.mat.txt",
                "/root/pat/subj02.mat.txt",
                "/root/control/subj12.mat.txt",
                "/root/control/subj03.mat.txt",
                "/root/pat/subj11.mat.txt",
                "/root/pat/subj13.mat.txt",
                "/root/pat/subj03.mat.txt",
            },
            {
                "/root/control/subj16.mat.txt",
                "/root/control/subj02.mat.txt",
                "/root/control/subj07.mat.txt",
                "/root/control/subj09.mat.txt",
                "/root/pat/subj19.mat.txt",
                "/root/pat/subj18.mat.txt",
                "/root/control/subj04.mat.txt",
                "/root/control/subj01.mat.txt",
                "/root/control/subj14.mat.txt",
                "/root/control/subj15.mat.txt",
                "/root/pat/subj07.mat.txt",
                "/root/control/subj05.mat.txt",
                "/root/pat/subj12.mat.txt",
            }
        };

        int classNumber = objs.length;
        Vector<Vector<MultivarSD>> classen = new Vector<Vector<MultivarSD>>();
        for (int i = 0; i < classNumber; i++) {            
            String[] grpI = objs[i];
            objAnz += grpI.length;
            Arrays.sort(grpI);
            Vector<MultivarSD> klasseI = new Vector<MultivarSD>();
            for (int j = grpI.length - 1; j >= 0; j--) {
                String s = grpI[j];
                klasseI.add(new MultivarSD(s));
            }
            classen.add(klasseI);
        }

        int seedNum = 0;
        int errors[] = new int[classNumber];
        for (int kl = 0; kl < classNumber; kl++) {
            for (int objNumInCl = 0; objNumInCl < classen.get(kl).size(); objNumInCl++) {

                Vector<Vector<MultivarSD>> modSet = new Vector<Vector<MultivarSD>>();
                for (int i = 0; i < classNumber; i++) {
                    Vector<MultivarSD> vmsd = new Vector<MultivarSD>(classen.get(i));
                    modSet.add(vmsd);
                }

                Vector<MultivarSD> testSet = new Vector<MultivarSD>();

                
                testSet.add(modSet.get(kl).remove(objNumInCl));
                Vector<Vector<MultivarSD>> trModSets = new Vector<Vector<MultivarSD>>();
                for (int i = 0; i < classNumber; i++) {
                    Vector<MultivarSD> vmsd = new Vector<MultivarSD>(modSet.get(i));
                    trModSets.add(vmsd);
                }

                ///////////////////////////////////////////////////////////////////////////
                //// Model
                /////////////////////////////////////////////////////////////////////////// 
                Vector<Vector<Modell>> classenModels = new Vector<Vector<Modell>>();
                for (int i = 0; i < classNumber; i++) {
                    Vector<Modell> modI = ModelBilder.ModellBildung(modSet.get(i), false);
                    classenModels.add(modI);
                }

                
                
                Vector<CPoint> relMod = Diff.diff(classenModels, trModSets);

                
                errors[kl] += Test.test4(classenModels, testSet, kl, relMod);
            }
        }
        int errNum = 0;        

        System.out.print(": err.  = (");
        for (int d : errors) {
            errNum += d;
            System.out.print(d + " ");
        }
        
        seedNum++;
        System.out.println(
                ") " + (errNum) + ";  " +
                Math.round((1 - (errNum + 0.0) / objAnz) * 1000) / 10.0 + "%");
        for (int i = 0; i < Test.errorsInModels.length; i++) {
            System.out.println((i + 1) + ": " + Test.errorsInModels[i]);
        }    
    }
}



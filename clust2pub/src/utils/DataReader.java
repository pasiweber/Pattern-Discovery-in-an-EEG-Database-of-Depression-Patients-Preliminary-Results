/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package utils;

import java.io.BufferedInputStream;
import java.io.DataInputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.StringTokenizer;
import java.util.Vector;


public class DataReader {

    private DataInputStream in;
    public Vector<Integer> myInps = new Vector<Integer>();

    public DataReader(String filename) {     
        try {
            in = new DataInputStream(
                    new BufferedInputStream(
                    new FileInputStream(filename)));
        } catch (IOException e) {
            System.err.println(e.toString());
        }
    }

    public Vector<Vector<Double>> getData() {

        Vector<Vector<Double>> data = new Vector<Vector<Double>>();
        try {
            String buf;
            while ((buf = in.readLine()) != null) {
                Vector<Double> a = new Vector<Double>();
                StringTokenizer st = new StringTokenizer(buf);
                while (st.hasMoreTokens()) {
                    Double d = Double.parseDouble(st.nextToken());
                    a.add(d);
                }
                data.add(a);
            }

            in.close();
        } catch (IOException e) {
            System.err.println(e.toString());
        }

        Vector<Vector<Double>> rez = new Vector<Vector<Double>>();        
        for (int i = 0; i < data.get(0).size(); i++) {
            rez.add(new Vector<Double>());
        }
        for (int i = 0; i < data.size(); i++) {
            Vector<Double> vector = data.elementAt(i);
            for (int j = 0; j < vector.size(); j++) {
                Double double1 = vector.elementAt(j);
                rez.get(j).add(i, double1);
            }
        }

        
        if(myInps.size() == 0) {
            return rez;
        }
        for (int i = rez.size() - 1; i >= 0; i--) {
            if (!myInps.contains(i + 1)) {            
                rez.removeElementAt(i);
            }
        }
                

        return rez;
    }
}


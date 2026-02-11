/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package utils;

import java.awt.Point;


public class CPoint extends Point {

    private double Color;
    public int z;

    public CPoint(int x, int y, int z, double c) {
        super(x, y);
        this.z = z;
        Color = c;
    }

    public double getColor() {
        return Color;
    }
}

package model;

import java.awt.*;

import static java.lang.Math.sqrt;

public class Equilateral extends Shape {
    private int[] abcisses;
    private int[] ordonnes;
    private int nombreSommet=3;

    public Equilateral(Color color, Point pInit, Point pEnd, int width) {
        super(color,width);
        int side = Math.abs(pEnd.x - pInit.x);

        int minX = Math.min(pInit.x, pEnd.x);
        int minY = Math.min(pInit.y, pEnd.y);

        int height = (int) (side * Math.sqrt(3) / 2.0);

        int x1 = minX + (side / 2);
        int y1 = minY;

        // Point en bas à gauche
        int x2 = minX;
        int y2 = minY + height;

        // Point en bas à droite
        int x3 = minX + side;
        int y3 = minY + height;

        this.abcisses = new int[]{x1, x2, x3};
        this.ordonnes = new int[]{y1, y2, y3};
    }

    @Override
    public void draw(Graphics g) {
        g.setColor(this.color);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setColor(this.color);
        g2d.setStroke(new BasicStroke(this.Width));
        g.drawPolygon(abcisses, ordonnes, 3);
    }
}

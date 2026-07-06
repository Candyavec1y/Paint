package model;

import java.awt.*;
import java.util.ArrayList;

public class Triangle extends Shape {
    private int[] abcisses;
    private int[] ordonnes;
    private int nombreSommet=3;

    public Triangle(Color color, Point pInit, Point pEnd,int width) {
        super(color,width);
        int minX = Math.min(pInit.x, pEnd.x);
        int maxX = Math.max(pInit.x, pEnd.x);
        int minY = Math.min(pInit.y, pEnd.y);
        int maxY = Math.max(pInit.y, pEnd.y);

        // Point en haut au milieu
        int x1 = (minX + maxX) / 2;
        int y1 = minY;

        // Point en bas à gauche
        int x2 = minX;
        int y2 = maxY;

        // Point en bas à droite
        int x3 = maxX;
        int y3 = maxY;

        this.abcisses = new int[]{x1, x2, x3};
        this.ordonnes = new int[]{y1, y2, y3};

    }

    @Override
    public void draw(Graphics g) {
        g.setColor(this.color);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setColor(this.color);
        g2d.setStroke(new BasicStroke(this.Width));
        g.drawPolygon(abcisses,ordonnes,nombreSommet);
    }
}

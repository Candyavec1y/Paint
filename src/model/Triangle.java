package model;

import java.awt.*;
import java.util.ArrayList;

public class Triangle extends Shape {
    private int[] abcisses;
    private int[] ordonnes;
    private int nombreSommet=3;

    public Triangle(Color color, Point pInit, Point pEnd) {
        super(color);
        int minX = Math.min(pInit.x, pEnd.x);
        int maxX = Math.max(pInit.x, pEnd.x);
        int minY = Math.min(pInit.y, pEnd.y);
        int maxY = Math.max(pInit.y, pEnd.y);

        // 2. Calculer les 3 points du triangle isocèle

        // Point 1 : En haut au milieu
        int x1 = (minX + maxX) / 2;
        int y1 = minY;

        // Point 2 : En bas à gauche
        int x2 = minX;
        int y2 = maxY;

        // Point 3 : En bas à droite
        int x3 = maxX;
        int y3 = maxY;

        // 3. Stocker ces points dans les tableaux pour la méthode drawPolygon
        this.abcisses = new int[]{x1, x2, x3};
        this.ordonnes = new int[]{y1, y2, y3};

    }

    @Override
    public void draw(Graphics g) {
        g.setColor(this.color);
        g.drawPolygon(abcisses,ordonnes,nombreSommet);
    }
}

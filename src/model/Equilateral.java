package model;

import java.awt.*;

import static java.lang.Math.sqrt;

public class Equilateral extends Shape {
    private int[] abcisses;
    private int[] ordonnes;
    private int nombreSommet=3;

    public Equilateral(Color color, Point pInit, Point pEnd) {
        super(color);
        int side = Math.abs(pEnd.x - pInit.x);

        // 2. On trouve le point de départ en haut à gauche
        int minX = Math.min(pInit.x, pEnd.x);
        int minY = Math.min(pInit.y, pEnd.y);

        // 3. Calcul mathématique de la hauteur : h = côté * (√3 / 2)
        // (On convertit en "int" à la fin car les pixels sont des nombres entiers)
        int height = (int) (side * Math.sqrt(3) / 2.0);

        // 4. Calculer les 3 sommets

        // Point 1 : Le sommet (en haut au milieu)
        int x1 = minX + (side / 2);
        int y1 = minY;

        // Point 2 : En bas à gauche
        int x2 = minX;
        int y2 = minY + height;

        // Point 3 : En bas à droite
        int x3 = minX + side;
        int y3 = minY + height;

        // 5. Stocker ces points dans les tableaux
        this.abcisses = new int[]{x1, x2, x3};
        this.ordonnes = new int[]{y1, y2, y3};
    }

    @Override
    public void draw(Graphics g) {
        g.setColor(this.color);
        // On trace le polygone à 3 côtés
        g.drawPolygon(abcisses, ordonnes, 3);
    }
}

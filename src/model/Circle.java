package model;

import java.awt.*;

public class Circle extends Shape {
    private Point topLeft;
    private int width;
    private int height;

    public Circle(Color color, Point pInit, Point pEnd) {
        super(color);
        this.width = Math.abs(pEnd.getX() - pInit.getX());
        this.height = Math.abs(pEnd.getY() - pInit.getY());
        this.topLeft = pInit;
    }

    @Override
    public void draw(Graphics g) {
        g.setColor(this.color);
        g.drawOval(topLeft.getX(), topLeft.getY(), width, height);
    }
}

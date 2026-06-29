package model;

import java.awt.*;
import java.awt.Color;
import java.awt.Graphics;
import model.Point;


public class Rectangle extends Shape{
    private int width;
    private int height;
    private Point topLeft;


    public Rectangle(Color color, Point pInit, Point pEnd) {
        super(color);
        this.width = Math.abs(pEnd.x - pInit.x);
        this.height = Math.abs(pEnd.y - pInit.y);
        this.topLeft = pInit;
    }

    @Override
    public void draw(Graphics g) {
        g.setColor(this.color);
        g.drawRect(topLeft.x, topLeft.y, width, height);
    }
}

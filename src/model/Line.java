package model;

import java.awt.*;

public class Line extends Shape{
    private Point p1;
    private Point p2;

    public Line(Color color, Point p1, Point p2) {
        super(color);
        this.p1 = p1;
        this.p2 = p2;
    }

    public Line(Color color) {
        super(color);
    }


    @Override
    public void draw(Graphics g){
        super.draw(g);
        g.drawLine(p1.getX(),p1.getY(),p2.getX(),p2.getY());
    }
}

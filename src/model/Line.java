package model;

import java.awt.*;

public class Line extends Shape{
    private Point p1;
    private Point p2;

    public Line(Color color, Point p1, Point p2,int width) {
        super(color,width);
        this.p1 = p1;
        this.p2 = p2;
    }


    @Override
    public void draw(Graphics g){
        super.draw(g);
        g.setColor(this.color);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setColor(this.color);
        g2d.setStroke(new BasicStroke(this.Width));
        g.drawLine(p1.getX(),p1.getY(),p2.getX(),p2.getY());
    }
}

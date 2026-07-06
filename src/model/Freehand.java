package model;

import java.awt.*;

public class Freehand extends Shape{
    private Point center;
    private int radius;

    public Freehand(Color color, Point center, int radius) {
        super(color,radius);
        this.center = center;
        this.radius = radius;
    }

    @Override
    public void draw(Graphics g){
        g.setColor(this.color);
        int x = center.x - radius;
        int y = center.y - radius;
        g.fillOval(x,y,2*this.radius,2*this.radius);
    }
}

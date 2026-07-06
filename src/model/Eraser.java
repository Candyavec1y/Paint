package model;

import java.awt.*;

public class Eraser extends Shape{
    private Point center;
    private int radius;

    public Eraser(Point center, int radius) {
        super(Color.WHITE,radius);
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

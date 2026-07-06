package model;

import java.awt.*;

public class Truck extends Shape{
    private int x;
    private int y;
    private Point topLeft;
    private int c;
    private int b;
    private int d;
    private int a;
    private int e;


    public Truck(Color color, Point pInit, Point pEnd,int width) {
        super(color,width);
        //gros rect
        this.x = Math.abs(pEnd.x - pInit.x);
        this.y = Math.abs(pEnd.y - pInit.y);
        this.topLeft = pInit;

        //camion
        this.c=5;
        this.b= (int) (0.25*x);
        this.a= (int) (0.2*y);
        this.d=10;
        this.e=(int) (0.1*y);

    }

    @Override
    public void draw(Graphics g) {
        g.setColor(this.color);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setColor(this.color);
        g2d.setStroke(new BasicStroke(this.Width));
        g.drawRect(topLeft.x, topLeft.y, x-b, y-a);
        g.drawRect(topLeft.x+x-b, topLeft.y+a, b, y-2*a);
        g.drawRect(topLeft.x+x-b+c, topLeft.y+a+c, b-2*c, e);
        g.drawOval(topLeft.x+d,topLeft.y+y-a,a,a);
        g.drawOval(topLeft.x+x-b,topLeft.y+y-a,a,a);
    }
}

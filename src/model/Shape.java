package model;

import java.awt.*;

public abstract class Shape {
    public Color color;
    public int Width;

    public Shape(Color color, int width) {
        this.color = color;
        this.Width=width;
    }

    public void setColor(Color color) {
        this.color = color;
    }

    public void setWidth(int width) {
        this.Width = width;
    }

    public void draw(Graphics g){
        g.setColor(this.color);
    }
}

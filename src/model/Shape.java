package model;

import java.awt.*;
import java.lang.classfile.attribute.ConstantValueAttribute;

public abstract class Shape {
    public Color color;

    public Shape(Color color) {
        this.color = color;
    }

    public void setColor(Color color) {
        this.color = color;
    }

    public void draw(Graphics g){
        g.setColor(this.color);
    }
}

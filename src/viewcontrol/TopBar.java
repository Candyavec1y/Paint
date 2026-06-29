package viewcontrol;

import model.EnumShape;
import model.Enumcolor;
import model.Shape;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TopBar extends JPanel implements ActionListener {
    private JComboBox dropdownColor;
    private JComboBox dropdownShape;

    public TopBar() {
        super();
        Enumcolor[] colors= Enumcolor.values();
        EnumShape[] shapes= EnumShape.values();
        this.dropdownColor = new JComboBox(colors);
        this.add(this.dropdownColor);
        this.dropdownShape= new JComboBox(shapes);
        this.add(this.dropdownShape);
        this.dropdownColor.addActionListener(this);
        this.dropdownShape.addActionListener(this);
    }

    static void main() {
        JFrame window = new JFrame();
        TopBar bar = new TopBar();
        window.add(bar);
        window.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        System.out.println("couleur="+this.getSelectedcolor());
        System.out.println("shape="+this.getSelectedshape());
    }

    public Object getSelectedcolor(){
        return this.dropdownColor.getSelectedItem();
    }
    public Object getSelectedshape(){
        return this.dropdownShape.getSelectedItem();
    }
}

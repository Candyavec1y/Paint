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
    private JButton clearButton;
    private JButton undoButton;

    private class ClearListener implements ActionListener {

        @Override
        public void actionPerformed(ActionEvent e) {
            System.out.println("button pressed: clear");
        }
    }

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
        this.clearButton=new JButton("clear");
        this.undoButton=new JButton("undo");
        this.add(this.clearButton);
        this.add(this.undoButton);
        this.clearButton.addActionListener(new ClearListener());

        class UndoListener implements ActionListener {

            @Override
            public void actionPerformed(ActionEvent e) {
                System.out.println("button pressed: undo");
            }
        }

        this.undoButton.addActionListener(new UndoListener());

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

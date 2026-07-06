package viewcontrol;

import model.EnumShape;
import model.Enumcolor;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TopBar extends JPanel implements ActionListener {
    private JComboBox dropdownColor;
    private JComboBox dropdownShape;
    private JButton clearButton;
    private JButton undoButton;
    private Window window;
    private JButton eraserButton;
    private JComboBox dropdownWidth;

    private class ClearListener implements ActionListener {

        @Override
        public void actionPerformed(ActionEvent e) {
            System.out.println("button pressed: clear");
            window.clear();
        }
    }



    public TopBar(Window w) {
        super();
        //color and shape
        Enumcolor[] colors= Enumcolor.values();
        EnumShape[] shapes= EnumShape.values();
        this.dropdownColor = new JComboBox(colors);
        this.add(this.dropdownColor);
        this.dropdownShape= new JComboBox(shapes);
        this.add(this.dropdownShape);
        this.dropdownColor.addActionListener(this);
        this.dropdownShape.addActionListener(this);

        //width
        Integer[] widths = {2, 5, 10, 15, 20};
        this.dropdownWidth = new JComboBox<>(widths);
        this.add(this.dropdownWidth);
        this.dropdownWidth.addActionListener(this);

        //clear et undo
        this.clearButton=new JButton("clear");
        this.undoButton=new JButton("undo");
        this.add(this.clearButton);
        this.add(this.undoButton);

        this.clearButton.addActionListener(new ClearListener());

        class UndoListener implements ActionListener {

            @Override
            public void actionPerformed(ActionEvent e) {
                System.out.println("button pressed: undo");
                window.undo();
            }
        }

        this.undoButton.addActionListener(new UndoListener());

        //window
        this.window=w;

        //eraser
        this.eraserButton=new JButton("enable eraser");
        eraserButton.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                if (eraserButton.getText().equals("Enable Eraser")) {
                    window.enableEraser();
                    eraserButton.setText("Disable Eraser");
                } else {
                    window.disableEraser();
                    eraserButton.setText("Enable Eraser");
                }
            }

        });
        this.add(eraserButton);

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        System.out.println("couleur="+this.getSelectedcolor());
        System.out.println("shape="+this.getSelectedshape());
        System.out.println("shape="+this.getSelectedwidth());
    }

    public Object getSelectedcolor(){
        return this.dropdownColor.getSelectedItem();
    }
    public Object getSelectedshape(){
        return this.dropdownShape.getSelectedItem();
    }
    public Object getSelectedwidth(){
        return this.dropdownWidth.getSelectedItem();
    }
}

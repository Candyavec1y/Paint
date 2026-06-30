package viewcontrol;

import model.*;
import model.Point;
import model.Rectangle;
import model.Shape;
import model.Triangle;

import java.util.ArrayList;
import java.util.List;
import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;


import static model.EnumShape.*;


public class GraphicalArea extends JPanel implements MouseListener, MouseMotionListener {
    private BottomBar bottomBar;
    private TopBar topBar;
    private Point pInit;
    private Point pEnd;
    private boolean isDrawing;
    private List<Shape> shapes;
    private boolean isErasing;

    public GraphicalArea(BottomBar bottomBar, TopBar topBar) {
        super();
        this.bottomBar=bottomBar;
        this.topBar=topBar;
        this.addMouseMotionListener(this);
        this.addMouseListener(this);
        this.setBackground(Color.WHITE);
        pInit=new Point(0,0);
        pEnd=new Point(0,0);
        isDrawing=false;
        shapes= new ArrayList<Shape>();
        isErasing=false;
    }

    @Override
    public void mousePressed(MouseEvent e) {
        this.pInit = new Point(e.getX(), e.getY());
        this.pEnd = this.pInit;
        this.isDrawing = true;
        this.draw();
        this.bottomBar.setWelcomeMessage("release to view the shape");
    }

    @Override
    public void mouseDragged(MouseEvent e) {
        this.pEnd = new Point(e.getX(), e.getY());
        this.draw();
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        this.pEnd = new Point(e.getX(), e.getY());
        this.isDrawing = false;
        this.bottomBar.setWelcomeMessage("Click to initiate a shape");
        this.draw();
    }

    @Override
    public void mouseMoved(MouseEvent e) {
        this.bottomBar.mouseMovement(e);


    }

    @Override
    public void mouseClicked(MouseEvent e) {
        this.bottomBar.setWelcomeMessage("release to view the shape");

    }

    @Override
    public void mouseEntered(MouseEvent e) {

    }

    @Override
    public void mouseExited(MouseEvent e) {

    }

    private void draw() {
        // 1. Récupération de la couleur
        if (this.isErasing) {
            this.erase();
            return; // On stoppe l'exécution de draw() ici.
        }
        Object selectedcolor = this.topBar.getSelectedcolor();
        Color colors = Color.BLACK;
        String colorStr = selectedcolor.toString();
        if ("RED".equals(colorStr)) {
            colors = Color.RED; }
        else if ("BLUE".equals(colorStr)) {
            colors = Color.BLUE; }
        else if ("GREEN".equals(colorStr)) {
            colors = Color.GREEN; }
        else if ("YELLOW".equals(colorStr)) {
            colors = Color.YELLOW; }

        //Création de la forme
        Shape newShape = null;
        switch (this.topBar.getSelectedshape()) {
            case LINE:
                newShape = new Line(colors, pInit, pEnd);
                newShape.setColor(colors);
                break;

            case CIRCLE:
                newShape = new Circle(colors, pInit, pEnd);
                break;

            case RECTANGLE:
                newShape = new Rectangle(colors, pInit, pEnd);
                break;

            case TRIANGLE:
                newShape = new Triangle(colors, pInit, pEnd);
                break;

            case EQUILATERAL:
                newShape = new Equilateral(colors, pInit, pEnd);
                break;
            case TRUCK:
                newShape = new Truck(colors, pInit, pEnd);
                break;

            default:
                throw new IllegalStateException("Unexpected value: " + this.topBar.getSelectedshape());
        }

        if (this.isDrawing) {
            if (this.shapes.isEmpty() || pInit.equals(pEnd)) {
                this.shapes.add(newShape);
            } else {
                this.shapes.set(this.shapes.size() - 1, newShape);
            }
        } else {
            if (!this.shapes.isEmpty()) {
                this.shapes.set(this.shapes.size() - 1, newShape);
            }
        }
        this.repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        for (Shape s : this.shapes) {
            s.draw(g);
        }
    }

    public void clear(){
        this.shapes=new ArrayList<Shape>();
        this.repaint();
    }

    public void undo(){
        this.shapes.remove(shapes.size()-1);
        this.repaint();
    }

    public void enableEraser(){
        this.isErasing=true;
    }

    public void disableEraser(){
        this.isErasing=false;
    }
    public void erase(){
        Eraser eraser=new Eraser(this.pEnd,20);
        this.shapes.add(eraser);
        this.repaint();
    }

}
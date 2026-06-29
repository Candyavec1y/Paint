package viewcontrol;

import model.Line;
import model.Point;
import model.Shape;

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
    private boolean b;
    private List<Shape> shapes;

    public GraphicalArea(BottomBar bottomBar, TopBar topBar) {
        super();
        this.bottomBar=bottomBar;
        this.topBar=topBar;
        this.addMouseMotionListener(this);
        this.addMouseListener(this);
        this.setBackground(Color.WHITE);
        pInit=new Point(0,0);
        pEnd=new Point(0,0);
        b=true;
        shapes= new ArrayList<Shape>();
    }

    @Override
    public void mouseDragged(MouseEvent e) {
        this.pEnd=new Point(e.getX(),e.getY());
        this.draw();

    }

    @Override
    public void mouseMoved(MouseEvent e) {
        this.bottomBar.mouseMovement(e);


    }

    @Override
    public void mouseClicked(MouseEvent e) {

    }

    @Override
    public void mousePressed(MouseEvent e) {
        this.pInit=new Point(e.getX(),e.getY());
        System.out.println("debut: "+pInit.toString());
        this.bottomBar.setWelcomeMessage("release to view the shape");
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        this.pEnd=new Point(e.getX(),e.getY());
        System.out.println("fin: "+pEnd.toString());
        this.bottomBar.setWelcomeMessage("Click to initiate a shape");
        this.draw();
    }

    @Override
    public void mouseEntered(MouseEvent e) {

    }

    @Override
    public void mouseExited(MouseEvent e) {

    }

    private void draw(){
        Graphics g =this.getGraphics();
        //Color color= this.topBar.getSelectedcolor();
        switch (this.topBar.getSelectedshape()){
            case LINE:
                Line line= new Line(Color.BLACK,pInit,pEnd);
                line.draw(g);
                break;
            default:
                throw new IllegalStateException("Unexpected value: " + this.topBar.getSelectedshape());
        }

        //public paintComponent(Graphics g){
            //g.

        }

}

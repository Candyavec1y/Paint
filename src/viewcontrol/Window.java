package viewcontrol;

import javax.swing.*;
import java.awt.*;

public class Window extends JFrame {
    private BottomBar bottomBar;//pas oublier private
    private GraphicalArea graphicalArea;
    private MyWindowListener myWindowListener;
    private TopBar topBar;

    public Window() throws HeadlessException {
        super();
        this.bottomBar=new BottomBar();
        this.topBar=new TopBar();
        this.graphicalArea=new GraphicalArea(this.bottomBar,this.topBar);
        this.myWindowListener=new MyWindowListener();

        this.setSize(400,400);
        this.setTitle("window");
        this.setLocationRelativeTo(null);

        this.addWindowListener(myWindowListener);
        this.add(this.bottomBar,BorderLayout.SOUTH);
        this.add(this.graphicalArea,BorderLayout.CENTER);
        this.add(this.topBar,BorderLayout.NORTH);

        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setVisible(true);
    }

    static void main() {
        Window w= new Window();
    }
}

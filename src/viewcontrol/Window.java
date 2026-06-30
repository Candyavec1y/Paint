package viewcontrol;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Window extends JFrame {
    private BottomBar bottomBar;//pas oublier private
    private GraphicalArea graphicalArea;
    private MyWindowListener myWindowListener;
    private TopBar topBar;

    public Window() throws HeadlessException {
        super();
        this.bottomBar=new BottomBar();
        this.topBar=new TopBar(this);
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

        //menubar
        JMenuBar menuBar=new JMenuBar();
        this.setJMenuBar(menuBar);
        JMenu file=new JMenu("Files");
        menuBar.add(file);
        JMenuItem close=new JMenuItem("Close");
        file.add(close);

        close.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });

    }

    public void clear(){
        this.graphicalArea.clear();
    }

    public void undo(){
        this.graphicalArea.undo();
    }

    public void enableEraser(){
        this.graphicalArea.enableEraser();
    }

    public void disableEraser(){
        this.graphicalArea.disableEraser();
    }

    static void main() {
        Window w= new Window();
    }
}

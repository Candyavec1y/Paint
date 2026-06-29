package viewcontrol;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseEvent;

public class BottomBar extends JPanel {
    private JLabel welcomeMessage;
    private JLabel xMouse;
    private JLabel yMouse;

    public BottomBar() {
        super();
        this.welcomeMessage=new JLabel("welcome");
        this.xMouse=new JLabel("x=");
        this.yMouse=new JLabel("y=");
        this.add(welcomeMessage);
        this.add(xMouse);
        this.add(yMouse);
        this.setBackground(Color.PINK);
        this.welcomeMessage.setForeground(Color.BLUE);
    }

    public JLabel getWelcomeMessage() {
        return welcomeMessage;
    }

    public JLabel getxMouse() {
        return xMouse;
    }

    public JLabel getyMouse() {
        return yMouse;
    }

    public void setWelcomeMessage(String welcomeMessage) {
        this.remove(this.welcomeMessage);
        this.welcomeMessage = new JLabel(welcomeMessage);
        this.add(this.welcomeMessage);
    }
    public void mouseMovement(MouseEvent evt){
        this.xMouse.setText("x="+evt.getX());
        this.yMouse.setText("y="+evt.getY());
    }
}

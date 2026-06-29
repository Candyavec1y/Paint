package viewcontrol;

import java.awt.event.WindowEvent;
import java.awt.event.WindowListener;

public class MyWindowListener implements WindowListener {
    @Override
    public void windowOpened(WindowEvent e) {
        System.out.println("fenetre ouverte");

    }

    @Override
    public void windowClosing(WindowEvent e) {
        System.out.println("fenetre en fermeture");

    }

    @Override
    public void windowClosed(WindowEvent e) {
        System.out.println("fenetre fermée");

    }

    @Override
    public void windowIconified(WindowEvent e) {
        System.out.println("fenetre in icon state");

    }

    @Override
    public void windowDeiconified(WindowEvent e) {
        System.out.println("fenetre in normal state");


    }

    @Override
    public void windowActivated(WindowEvent e) {
        System.out.println("fenetre active");

    }

    @Override
    public void windowDeactivated(WindowEvent e) {
        System.out.println("fenetre non longer active");

    }
}

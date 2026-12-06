package view;

import controller.Controller;
import model.*;

import javax.swing.*;
import java.awt.*;

public class MainWindow extends JFrame {

    public MainWindow(Controller controller){
        super("Quoridor");
        setSize(950, 750);
        setMinimumSize(new Dimension(950, 750));
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
    }

    public void showScreen(JPanel screen) {
        setContentPane(screen);
        revalidate();
        repaint();
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }
}

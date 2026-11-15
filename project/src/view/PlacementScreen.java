package view;

import controller.Controller;
import model.Game;

import javax.swing.*;
import java.awt.*;

public class PlacementScreen extends JPanel {

    private Controller m_controller;

    public PlacementScreen(Controller controller)
    {
        m_controller = controller;
        setPreferredSize(new Dimension(850, 650));
        JLabel titleLabel = new JLabel("Placement Screen");
        this.add(titleLabel);
    }
}

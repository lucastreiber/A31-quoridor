package view;

import controller.Controller;
import model.Game;

import javax.swing.*;
import java.awt.*;

public class PlacementScreen extends JPanel {

    private Controller m_controller;
    //private Game m_game;

    public PlacementScreen(Controller controller)
    {
        m_controller = controller;
        setPreferredSize(new Dimension(850, 650));
    }
}

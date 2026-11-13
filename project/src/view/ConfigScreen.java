package view;

import controller.Controller;
import model.Game;

import javax.swing.*;
import java.awt.*;

public class ConfigScreen extends JPanel {

    private Controller m_controller;
    //private Game m_game;

    public ConfigScreen(Controller controller)
    {
        m_controller = controller;
        setPreferredSize(new Dimension(850, 650));
    }
}

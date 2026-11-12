package controller;

import model.Game;
import view.ConfigScreen;

import javax.swing.*;
import java.awt.*;

public class Controller {

    private JFrame m_frame;
    private Game m_game;

    public Controller() {
        m_frame = new JFrame("Quoridor");
        m_frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public void showConfigScreen() {
        showScreen(new ConfigScreen(this));
    }

    private void showScreen(JPanel screen) {
        m_frame.setContentPane(screen);
        m_frame.pack();
        m_frame.setLocationRelativeTo(null);
        m_frame.setVisible(true);
    }
}

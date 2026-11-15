package view;

import controller.Controller;
import model.Game;

import javax.swing.*;
import java.awt.*;

public class ConfigScreen extends JPanel {

    private Controller m_controller;

    public ConfigScreen(Controller controller) {
        m_controller = controller;
        setPreferredSize(new Dimension(850, 650));
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

        // We declare our screen components
        JLabel titleLbl = new JLabel("Quoridor");
        JButton playClassicBtn = new JButton("Classic Mode");
        JButton playPacManBtn = new JButton("Pac-Man Mode");

        // We customize our JButtons
        JButton[] buttonsList = {playClassicBtn, playPacManBtn};
        for (JButton btn : buttonsList) {
            btn.setFont(new Font("Arial", Font.BOLD, 18));
            btn.setForeground(Color.WHITE);

            btn.setBackground(new Color(40, 90, 200));
            btn.setOpaque(true);
            btn.setBorderPainted(false);
            btn.setFocusPainted(false);

            btn.setBorder(BorderFactory.createEmptyBorder(10, 25, 10, 25));
            btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        }

        // Same width for all buttons thanks to GridLayout
        JPanel buttonPanel = new JPanel(new GridLayout(0, 1, 0, 15));
        buttonPanel.setOpaque(false);
        for (JButton btn : buttonsList) {
            buttonPanel.add(btn);
        }

        // We add actions to our buttons
        playClassicBtn.addActionListener(actionEvent -> {
            m_controller.classicCreation();
        });

        playPacManBtn.addActionListener(actionEvent -> {
            m_controller.pacManCreation();
        });

        // We prevent BoxLayout from stretching the panel
        buttonPanel.setMaximumSize(buttonPanel.getPreferredSize());

        titleLbl.setFont(new Font("Arial", Font.BOLD, 64));
        titleLbl.setAlignmentX(Component.CENTER_ALIGNMENT);
        buttonPanel.setAlignmentX(Component.CENTER_ALIGNMENT);

        // We add 50 px between top and title = margin top
        add(Box.createVerticalStrut(50));
        add(titleLbl);
        add(Box.createVerticalStrut(50));
        add(buttonPanel);
    }
}

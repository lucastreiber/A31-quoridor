package view.panel.infoPanel;

import model.game.Game;
import model.superPacGum.SuperPacGumObserver;

import javax.swing.*;
import java.awt.*;

public class PacManInfoPanel extends InfoPanel implements SuperPacGumObserver {

    private JLabel m_livesRemainingLabel;
    private JLabel m_pacGumsEatLabel;

    public PacManInfoPanel() {
        super();
        Font statFont = new Font("Segoe UI", Font.PLAIN, 14);
        m_livesRemainingLabel = new JLabel();
        m_livesRemainingLabel.setFont(statFont);
        m_pacGumsEatLabel = new JLabel();
        m_pacGumsEatLabel.setFont(statFont);
    }

    // This method builds the Pac-Man block : its name, its lives and the eaten super pac-gums
    @Override
    public void setGame(Game game) {
        m_game = game;

        // The glue at the top and at the bottom center the players vertically
        add(Box.createVerticalGlue());

        JLabel nameLabel = new JLabel("Pac-Man");
        nameLabel.setForeground(new Color(195,201,0));
        nameLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));

        // Pac-Man's block : its name, then its 2 stats
        add(nameLabel);
        add(Box.createVerticalStrut(5));
        add(m_livesRemainingLabel);
        add(Box.createVerticalStrut(3));
        add(m_pacGumsEatLabel);
        add(Box.createVerticalStrut(3));

        add(Box.createVerticalGlue());

        refresh();
        revalidate();
        repaint();
    }

    // This method updates the lives and the eaten super pac-gums of Pac-Man
    @Override
    protected void refresh() {
        m_livesRemainingLabel.setText("Vies restantes : " + m_game.getLives());
        m_pacGumsEatLabel.setText("Super Pac-Gums mangées : " + m_game.getEatenGums());
    }

    // This method is triggered when the super pac-gum is eaten by Pac-Man
    @Override
    public void updateVisibility() {
        refresh();
    }
}

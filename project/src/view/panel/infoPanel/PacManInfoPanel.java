package view.panel.infoPanel;

import model.game.Game;
import model.superPacGum.SuperPacGumObserver;

import javax.swing.*;
import java.awt.*;

public class PacManInfoPanel extends InfoPanel implements SuperPacGumObserver {

    private JLabel m_nbLivesRemaining;
    private JLabel m_nbPacGumsEat;

    public PacManInfoPanel() {
        super();
        Font statFont = new Font("Segoe UI", Font.PLAIN, 14);
        m_nbLivesRemaining = new JLabel();
        m_nbLivesRemaining.setFont(statFont);
        m_nbPacGumsEat = new JLabel();
        m_nbPacGumsEat.setFont(statFont);
    }

    @Override
    public void setGame(Game game) {
        m_game = game;

        // The glue at the top and at the bottom center the players vertically
        add(Box.createVerticalGlue());

        JLabel nameLabel = new JLabel("Pac-Man");
        nameLabel.setForeground(new Color(195,201,0));
        nameLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));

        // One block per player : the name, then the 3 stats
        add(nameLabel);
        add(Box.createVerticalStrut(5));
        add(m_nbLivesRemaining);
        add(Box.createVerticalStrut(3));
        add(m_nbPacGumsEat);
        add(Box.createVerticalStrut(3));

        add(Box.createVerticalGlue());

        refresh();
        revalidate();
        repaint();
    }

    @Override
    protected void refresh() {
        m_nbLivesRemaining.setText("Vies restantes : " + m_game.getLives());
        m_nbPacGumsEat.setText("Super Pac-Gums mangées : " + m_game.getEatenGums());
    }

    @Override
    public void updateVisibility() {
        refresh();
    }
}

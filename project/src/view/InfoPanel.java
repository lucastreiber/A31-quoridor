package view;

import model.Game;
import model.pawn.PawnObserver;

import javax.swing.*;
import java.awt.*;

import static view.ViewStyle.CLASSIC_PAWN_COLORS;

public class InfoPanel extends JPanel implements PawnObserver {

    private Game m_game;
    // For each player : his name, and one label per stat
    private JLabel[] m_nameLabels;
    private JLabel[] m_remainingWallsLabels;
    private JLabel[] m_placedWallsLabels;
    private JLabel[] m_movesLabels;

    public InfoPanel() {
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
    }

    public void setGame(Game game) {
        m_game = game;
        game.addPawnObserver(this);

        // We rebuild the panel : the number of players may change from one game to another
        removeAll();
        int nbPlayers = game.getNbPawns();
        m_nameLabels = new JLabel[nbPlayers];
        m_remainingWallsLabels = new JLabel[nbPlayers];
        m_placedWallsLabels = new JLabel[nbPlayers];
        m_movesLabels = new JLabel[nbPlayers];

        Font statFont = new Font("Segoe UI", Font.PLAIN, 14);

        // The glue at the top and at the bottom center the players vertically
        add(Box.createVerticalGlue());

        for (int i = 0; i < nbPlayers; i++) {
            m_nameLabels[i] = new JLabel("Joueur " + (i + 1));
            m_nameLabels[i].setForeground(CLASSIC_PAWN_COLORS[i]);
            m_nameLabels[i].setFont(new Font("Segoe UI", Font.BOLD, 20));

            m_remainingWallsLabels[i] = new JLabel();
            m_placedWallsLabels[i] = new JLabel();
            m_movesLabels[i] = new JLabel();
            m_remainingWallsLabels[i].setFont(statFont);
            m_placedWallsLabels[i].setFont(statFont);
            m_movesLabels[i].setFont(statFont);

            // One block per player : the name, then the 3 stats
            add(m_nameLabels[i]);
            add(Box.createVerticalStrut(5));
            add(m_remainingWallsLabels[i]);
            add(Box.createVerticalStrut(3));
            add(m_placedWallsLabels[i]);
            add(Box.createVerticalStrut(3));
            add(m_movesLabels[i]);
            // Space between two players, but not after the last one
            if (i < nbPlayers - 1) {
                add(Box.createVerticalStrut(25));
            }
        }

        add(Box.createVerticalGlue());

        refresh();
        revalidate();
        repaint();
    }

    // Reads the state of the game and updates every stat label
    private void refresh() {
        for (int i = 0; i < m_nameLabels.length; i++) {
            m_remainingWallsLabels[i].setText("Murs restants : " + m_game.getRemainingWalls(i));
            m_placedWallsLabels[i].setText("Murs posés : " + m_game.getPlacedWalls(i));
            m_movesLabels[i].setText("Déplacements : " + m_game.getNbMoves(i));
        }
    }

    public void updatePawnMoved() { refresh(); }
    public void updatePawnStats() { refresh(); }
}


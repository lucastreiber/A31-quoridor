package view.panel.infoPanel;

import model.game.Game;
import model.pawn.PawnObserver;

import javax.swing.*;

public abstract class InfoPanel extends JPanel implements PawnObserver {

    protected Game m_game;
    // For each player : his name, and one label per stat
    protected JLabel[] m_nameLabels;
    protected JLabel[] m_remainingWallsLabels;
    protected JLabel[] m_placedWallsLabels;
    protected JLabel[] m_movesLabels;

    public InfoPanel() {
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
    }

    public abstract void setGame(Game game);

    // Reads the state of the game and updates every stat label
    protected abstract void refresh();

    public void updatePawnMoved() { refresh(); }
    public void updatePawnStats() { refresh(); }
}


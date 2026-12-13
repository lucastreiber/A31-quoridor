package view.panel.infoPanel;

import model.pawn.Pawn;
import model.pawn.PawnObserver;

import javax.swing.*;
import java.awt.*;

public class PawnStats extends JPanel implements PawnObserver {

    private Pawn m_pawn;
    private JLabel m_nameLabel;
    private JLabel m_remainingWallsLabel;
    private JLabel m_placedWallsLabel;
    private JLabel m_movesLabel;

    public PawnStats(Pawn pawn, String name, Color color) {
        m_pawn = pawn;
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setOpaque(false);

        m_nameLabel = new JLabel(name);
        m_nameLabel.setForeground(color);
        m_nameLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));

        Font statFont = new Font("Segoe UI", Font.PLAIN, 14);
        m_remainingWallsLabel = new JLabel();
        m_placedWallsLabel = new JLabel();
        m_movesLabel = new JLabel();
        m_remainingWallsLabel.setFont(statFont);
        m_placedWallsLabel.setFont(statFont);
        m_movesLabel.setFont(statFont);

        add(m_nameLabel);
        add(Box.createVerticalStrut(5));
        add(m_remainingWallsLabel);
        add(Box.createVerticalStrut(3));
        add(m_placedWallsLabel);
        add(Box.createVerticalStrut(3));
        add(m_movesLabel);

        refresh();
    }

    // This method reads the stats directly on the pawn and updates the labels
    private void refresh() {
        m_remainingWallsLabel.setText("Murs restants : " + m_pawn.getRemainingWalls());
        m_placedWallsLabel.setText("Murs posés : " + m_pawn.getPlacedWalls());
        m_movesLabel.setText("Déplacements : " + m_pawn.getNbMoves());
    }

    // This method is triggered when the pawn moves to another tile (or goes back to its start position)
    @Override
    public void updatePawnMoved() {refresh();}

    // This method is triggered when the stats of the pawn change (wall placed, life lost, ghost eaten)
    @Override
    public void updatePawnStats() {refresh(); }
}

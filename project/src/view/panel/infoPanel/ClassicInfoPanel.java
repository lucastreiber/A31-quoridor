package view.panel.infoPanel;

import model.game.Game;
import model.pawn.Pawn;
import model.pawn.PawnObserver;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

import static view.ViewStyle.CLASSIC_PAWN_COLORS;

public class ClassicInfoPanel extends InfoPanel {

    private ArrayList<PawnStats> m_stats = new ArrayList<>();

    // This method empties the panel : the stats of the pawns are added afterwards with addPawn()
    @Override
    public void setGame(Game game) {
        m_game = game;
        m_stats.clear();
        removeAll();
        // The glue at the top and at the bottom center the players vertically
        add(Box.createVerticalGlue());
        add(Box.createVerticalGlue());
    }

    // This method adds the stats block of a pawn below the previous ones
    @Override
    public PawnObserver addPawn(Pawn pawn) {
        // The display number and the color only depend on the order the pawns are added
        int number = m_stats.size();
        // Each new component goes just before the bottom glue (the last component)
        if (number > 0) {
            // The space between two players
            add(Box.createVerticalStrut(25), getComponentCount() - 1);
        }
        Color color = CLASSIC_PAWN_COLORS[number % CLASSIC_PAWN_COLORS.length];
        PawnStats stats = new PawnStats(pawn, "Joueur " + (number + 1), color);
        m_stats.add(stats);
        add(stats, getComponentCount() - 1);
        revalidate();
        repaint();
        return stats;
    }

    // This method does nothing : each PawnStats refreshes itself when its pawn changes
    @Override
    protected void refresh() {}
}

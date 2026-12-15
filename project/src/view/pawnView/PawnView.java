package view.pawnView;

import model.board.Position;
import model.game.Game;
import model.game.GameObserver;
import model.pawn.Pawn;
import model.pawn.PawnObserver;
import view.panel.BoardPanel;

import javax.swing.*;
import java.awt.*;

public abstract class PawnView extends JComponent implements PawnObserver, GameObserver {

    protected Game m_game;
    protected Pawn m_pawn;
    private BoardPanel m_board;

    public PawnView(Game game, Pawn pawn, BoardPanel board) {
        m_game = game;
        m_pawn = pawn;
        m_board = board;
        updatePosition();
    }

    // This method draws the pawn, with a thick outline when it has to play
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // The pawn is drawn inside the component, with a small inner margin
        int padding = 8;
        int size = getWidth() - 2 * padding;

        draw(g, padding, padding, size);

        // The pawn that has to play gets a thick black outline
        if (m_game.isPlaying() && m_pawn.getHasToPlay()) {
            Graphics2D g2 = (Graphics2D) g;
            g2.setColor(Color.BLACK);
            g2.setStroke(new BasicStroke(3));
            drawStroke(g2, padding, padding, size);
        }
    }

    // This method draws the pawn in the given square (different for each skin)
    protected abstract void draw(Graphics g, int x, int y, int size);
    // This method draws the outline that shows the pawn that has to play
    protected abstract void drawStroke(Graphics2D g2, int x, int y, int size);

    // This method moves the component onto the tile of the pawn
    private void updatePosition() {
        Position p = m_pawn.getPosition();
        int size = m_board.getTileSize();
        setBounds(m_board.x(p.getCol()), m_board.y(p.getRow()), size, size);
    }

    // This method is triggered when the pawn moves to another tile (or goes back to its start position)
    public void updatePawnMoved() {
        updatePosition();
        repaint();
    }

    // This method is triggered when the stats of the pawn change (wall placed, life lost, ghost eaten)
    public void updatePawnStats() {
        repaint();
    }

    // This method is triggered at the end of a turn, when the next pawn has to play
    public void updateCurrentPawn() {
        repaint();
    }

    // This method is triggered when the game goes into the placement step
    public void updatePlacement() {
        repaint();
    }
    // This method is triggered when the game goes into the playing step
    public void updatePlaying() {
        repaint();
    }
    // This method is triggered when the game is over
    public void updateEnd() {
        repaint();
    }

}

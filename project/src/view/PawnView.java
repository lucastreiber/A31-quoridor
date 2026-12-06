package view;

import model.*;
import model.pawn.PawnObserver;

import javax.swing.*;
import java.awt.*;

import static view.ViewStyle.*;

public abstract class PawnView extends JComponent implements PawnObserver, GameObserver {

    protected Game m_game;
    protected int m_index;
    private BoardPanel m_board;

    public PawnView(Game game, int index, BoardPanel board) {
        m_game = game;
        m_index = index;
        m_board = board;
        updatePosition();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // The pawn is drawn inside the component, with a small inner margin
        int padding = 8;
        int size = getWidth() - 2 * padding;

        draw(g, padding, padding, size);

        // The pawn that has to play gets a thick black outline
        if (m_game.getStep() == Step.PLAYING && m_index == m_game.getCurrentPawnIndex()) {
            Graphics2D g2 = (Graphics2D) g;
            g2.setColor(Color.BLACK);
            g2.setStroke(new BasicStroke(3));
            drawStroke(g2, padding, padding, size);
        }
    }

    public abstract void draw(Graphics g, int x, int y, int size);
    public abstract void drawStroke(Graphics2D g2, int x, int y, int size);

    public void updatePosition() {
        Position p = m_game.getPawnPosition(m_index);
        int size = m_board.getTileSize();
        setBounds(m_board.x(p.getCol()), m_board.y(p.getRow()), size, size);
    }

    public void updatePawnMoved() {
        updatePosition();
        repaint();
    }

    public void updatePawnStats() {
        repaint();
    }

    public void updateCurrentPawn() {
        repaint();
    }

    public void updateStep(Step step) {
        repaint();
    }

}

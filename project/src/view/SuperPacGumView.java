package view;

import model.*;

import javax.swing.*;
import java.awt.*;

public class SuperPacGumView extends JComponent implements SuperPacGumObserver {

    private Game m_game;
    private int m_index;

    public SuperPacGumView(Game game, int index, BoardPanel board) {
        m_game = game;
        m_index = index;
        Position p = game.getSPGPosition(index);
        int size = board.getTileSize();
        setBounds(board.x(p.getCol()), board.y(p.getRow()), size, size);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // The pacGum is drawn inside the component, with a small inner margin
        int padding = 8;
        int size = getWidth() - 2 * padding;

        g.setColor(Color.WHITE);
        g.fillOval(padding, padding, size, size);
    }

    public void updateVisibility() {
        setVisible(!m_game.isSPGEaten(m_index));
    }
}

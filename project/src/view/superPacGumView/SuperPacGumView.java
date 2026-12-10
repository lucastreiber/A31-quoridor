package view.superPacGumView;

import model.board.Position;
import model.game.Game;
import model.superPacGum.SuperPacGum;
import model.superPacGum.SuperPacGumObserver;
import view.panel.BoardPanel;

import javax.swing.*;
import java.awt.*;

public class SuperPacGumView extends JComponent implements SuperPacGumObserver {

    private Game m_game;
    private SuperPacGum m_spg;

    public SuperPacGumView(Game game, SuperPacGum spg, BoardPanel board) {
        m_game = game;
        m_spg = spg;
        Position p = spg.getPosition();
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
        setVisible(!m_spg.isEaten());
    }
}

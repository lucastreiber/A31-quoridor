package view.superPacGumView;

import model.board.Position;
import model.superPacGum.SuperPacGum;
import model.superPacGum.SuperPacGumObserver;
import view.panel.BoardPanel;

import javax.swing.*;
import java.awt.*;

public class SuperPacGumView extends JComponent implements SuperPacGumObserver {

    private SuperPacGum m_spg;

    public SuperPacGumView(SuperPacGum spg, BoardPanel board) {
        m_spg = spg;
        Position p = spg.getPosition();
        int size = board.getTileSize();
        setBounds(board.x(p.getCol()), board.y(p.getRow()), size, size);
    }

    // This method draws the super pac-gum as a white disc
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // The pac-gum is drawn inside the component, with a small inner margin
        int padding = 8;
        int size = getWidth() - 2 * padding;

        g.setColor(Color.WHITE);
        g.fillOval(padding, padding, size, size);
    }

    // This method is triggered when the super pac-gum is eaten by Pac-Man
    public void updateVisibility() {
        setVisible(!m_spg.isEaten());
    }
}

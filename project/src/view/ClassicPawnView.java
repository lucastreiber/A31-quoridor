package view;

import model.Game;
import model.pawn.Pawn;

import java.awt.*;

public class ClassicPawnView extends PawnView {

    public ClassicPawnView(Game game, Pawn pawn, BoardPanel boardPanel) {
        super(game, pawn, boardPanel);
        m_pawn.setColor(ViewStyle.getNextClassicColor());
    }

    @Override
    public void draw(Graphics g, int x, int y, int size) {
        g.setColor(m_pawn.getColor());
        g.fillOval(x, y, size, size);
    }

    @Override
    public void drawStroke(Graphics2D g2, int x, int y, int size) {
        g2.drawOval(x, y, size, size);
    }
}

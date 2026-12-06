package view;

import model.Game;

import java.awt.*;

public class ClassicPawnView extends PawnView {

    public ClassicPawnView(Game game, int index, BoardPanel boardPanel) {
        super(game, index, boardPanel);
    }

    @Override
    public void draw(Graphics g, int x, int y, int size) {
        g.setColor(ViewStyle.CLASSIC_PAWN_COLORS[m_index % ViewStyle.CLASSIC_PAWN_COLORS.length]);
        g.fillOval(x, y, size, size);
    }

    @Override
    public void drawStroke(Graphics2D g2, int x, int y, int size) {
        g2.drawOval(x, y, size, size);
    }
}

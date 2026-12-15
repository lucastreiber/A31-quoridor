package view.pawnView;

import model.game.Game;
import model.pawn.Pawn;
import view.panel.BoardPanel;
import view.ViewStyle;

import java.awt.*;

public class ClassicPawnView extends PawnView {

    private Color m_color;

    public ClassicPawnView(Game game, Pawn pawn, BoardPanel boardPanel) {
        super(game, pawn, boardPanel);
        setColor(ViewStyle.getNextClassicColor());
    }

    // This method draws the pawn as a disc of its color
    @Override
    protected void draw(Graphics g, int x, int y, int size) {
        g.setColor(getColor());
        g.fillOval(x, y, size, size);
    }

    // This method draws a circle around the pawn
    @Override
    protected void drawStroke(Graphics2D g2, int x, int y, int size) {
        g2.drawOval(x, y, size, size);
    }

    private void setColor(Color color) {
        m_color = color;
    }

    private Color getColor() {
        return m_color;
    }
}

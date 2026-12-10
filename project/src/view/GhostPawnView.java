package view;

import model.Game;
import model.pawn.Pawn;

import java.awt.*;

public class GhostPawnView extends PawnView {

    public GhostPawnView(Game game, Pawn pawn, BoardPanel boardPanel) {
        super(game, pawn, boardPanel);
        m_pawn.setIcon(ViewStyle.getNextGhostIcon());
    }

    @Override
    public void draw(Graphics g, int x, int y, int size) {
        if (m_pawn.isEaten()) {
            return;
        }
        g.drawImage(m_pawn.getIcon(), x, y, size, size, null);
    }

    @Override
    public void drawStroke(Graphics2D g2, int x, int y, int size) {
        g2.drawRoundRect(x - 3, y - 3, size + 6, size + 6, 12, 12);
    }
}

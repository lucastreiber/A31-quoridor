package view;

import model.Game;

import java.awt.*;

public class GhostPawnView extends PawnView {

    public GhostPawnView(Game game, int index, BoardPanel boardPanel) {
        super(game, index, boardPanel);
    }

    @Override
    public void draw(Graphics g, int x, int y, int size) {
        if (m_game.isPawnEaten(m_index)) {
            return;
        }
        Image image = ViewStyle.GHOST_PAWN_IMAGES[(m_index -1) % ViewStyle.GHOST_PAWN_IMAGES.length];
        g.drawImage(image, x, y, size, size, null);
    }

    @Override
    public void drawStroke(Graphics2D g2, int x, int y, int size) {
        g2.drawRoundRect(x - 3, y - 3, size + 6, size + 6, 12, 12);
    }
}

package view.pawnView;

import model.game.Game;
import model.pawn.Pawn;
import view.panel.BoardPanel;
import view.ViewStyle;

import java.awt.*;

public class PacManPawnView extends PawnView {

    public PacManPawnView(Game game, Pawn pawn, BoardPanel boardPanel) {
        super(game, pawn, boardPanel);
    }

    // This method draws the image of Pac-Man
    @Override
    protected void draw(Graphics g, int x, int y, int size) {
        Image image = ViewStyle.PACMAN_IMAGE;
        g.drawImage(image, x, y, size, size, null);
    }

    // This method draws a rounded square around Pac-Man
    @Override
    protected void drawStroke(Graphics2D g2, int x, int y, int size) {
        g2.drawRoundRect(x - 3, y - 3, size + 6, size + 6, 12, 12);
    }
}

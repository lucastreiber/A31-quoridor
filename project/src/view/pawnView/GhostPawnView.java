package view.pawnView;

import model.game.Game;
import model.pawn.Pawn;
import view.panel.BoardPanel;
import view.ViewStyle;

import java.awt.*;

public class GhostPawnView extends PawnView {

    private Image m_icon;

    public GhostPawnView(Game game, Pawn pawn, BoardPanel boardPanel) {
        super(game, pawn, boardPanel);
        setIcon(ViewStyle.getNextGhostIcon());
    }

    // This method draws the image of the ghost, unless it has been eaten
    @Override
    public void draw(Graphics g, int x, int y, int size) {
        if (m_pawn.isEaten()) {
            return;
        }
        g.drawImage(getIcon(), x, y, size, size, null);
    }

    // This method draws a rounded square around the ghost
    @Override
    public void drawStroke(Graphics2D g2, int x, int y, int size) {
        g2.drawRoundRect(x - 3, y - 3, size + 6, size + 6, 12, 12);
    }

    public void setIcon(Image image) {
        m_icon = image;
    }

    public Image getIcon() {
        return m_icon;
    }
}

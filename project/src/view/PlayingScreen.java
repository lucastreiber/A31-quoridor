package view;

import controller.Controller;
import model.BoardObserver;
import model.Game;
import model.GameObserver;
import model.Wall;
import model.pawn.PawnObserver;

import javax.swing.*;
import java.awt.*;

public class PlayingScreen extends  JPanel {

    private BoardPanel m_boardPnl;
    private InfoPanel m_infoPnl;

    public PlayingScreen(Controller controller)
    {
        m_boardPnl = new BoardPanel(controller);
        m_infoPnl = new InfoPanel();

        // The block : info panel on the left, board on the right, at their preferred size
        JPanel content = new JPanel(new BorderLayout());
        content.add(m_infoPnl, BorderLayout.WEST);
        content.add(m_boardPnl, BorderLayout.CENTER);

        // The screen keeps the block in its middle, whatever the size of the window
        setLayout(new GridBagLayout());
        add(content);
    }

    public void setGame(Game game) {
        m_boardPnl.setGame(game);
        m_infoPnl.setGame(game);
        // The info panel is a third of the board's width : 25 % / 75 % when the window is packed
        Dimension board = m_boardPnl.getPreferredSize();
        m_infoPnl.setPreferredSize(new Dimension(board.width / 3, board.height));
    }

}

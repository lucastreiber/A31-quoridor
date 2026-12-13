package view.screen;

import model.game.Game;

import controller.Controller;
import view.panel.BoardPanel;
import view.panel.infoPanel.InfoPanel;

import javax.swing.*;
import java.awt.*;

public class PlayingScreen extends  JPanel {

    private BoardPanel m_boardPanel;
    private InfoPanel m_infoPanel;

    public PlayingScreen(Controller controller, BoardPanel boardPanel, InfoPanel infoPanel)
    {
        m_boardPanel = boardPanel;
        m_infoPanel = infoPanel;

        // The block : info panel on the left, board on the right, at their preferred size
        JPanel content = new JPanel(new BorderLayout());
        content.add(m_infoPanel, BorderLayout.WEST);
        content.add(m_boardPanel, BorderLayout.CENTER);

        // The screen keeps the block in its middle, whatever the size of the window
        setLayout(new GridBagLayout());
        add(content);
    }

    // This method gives the info panel a third of the board's width
    public void setGame(Game game) {
        // The info panel is a third of the board's width : 25 % / 75 % when the window is packed
        Dimension board = m_boardPanel.getPreferredSize();
        m_infoPanel.setPreferredSize(new Dimension(board.width / 3, board.height));
    }

}

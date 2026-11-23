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

    private Controller m_controller;
    private BoardPanel m_boardPnl;
    private JPanel m_infoPnl;

    public PlayingScreen(Controller controller)
    {
        m_controller = controller;
        // GridBagLayout keeps the board in the middle of the screen
        setLayout(new GridBagLayout());
        setPreferredSize(new Dimension(850, 650));
        m_boardPnl = new BoardPanel(m_controller);
        add(m_boardPnl);
    }

    public void setGame(Game game) {
        m_boardPnl.setGame(game);
    }

}

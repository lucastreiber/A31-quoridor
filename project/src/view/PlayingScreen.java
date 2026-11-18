package view;

import controller.Controller;
import model.BoardObserver;
import model.Game;
import model.GameObserver;
import model.Wall;
import model.pawn.PawnObserver;

import javax.swing.*;
import java.awt.*;

public class PlayingScreen extends  JPanel implements GameObserver, BoardObserver, PawnObserver {

    private Controller m_controller;
    private Game m_game;

    public PlayingScreen(Controller controller)
    {
        m_controller = controller;
        setPreferredSize(new Dimension(850, 650));
        JLabel titleLabel = new JLabel("Playing Screen");
        this.add(titleLabel);
    }

    public void setGame(Game game) {
        m_game = game;
        game.addObserver(this);
        game.addBoardObserver(this);
        game.addPawnObserver(this);
    }

    @Override
    public void updateGameOver() {

    }

    @Override
    public void updateWallPlaced(Wall wall) {

    }

    @Override
    public void updateCurrentPawn() {

    }

}

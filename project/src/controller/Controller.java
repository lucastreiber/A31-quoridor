package controller;

import model.*;
import view.MainWindow;

import java.util.ArrayList;
import java.util.List;

public class Controller {

    private Game m_game;
    private GameFactory m_factory;
    private MainWindow m_window;

    public Controller() {
        m_factory = new GameFactory();
    }

    public void setWindow(MainWindow window) {
        m_window = window;
    }

    public void classicCreation(Integer nbPlayer, Integer gridSize, Integer nbWalls, Boolean againstBot)
    {
        m_game = m_factory.createClassic(nbPlayer, gridSize, nbWalls, againstBot);
        m_window.setGame(m_game);
        m_game.addObserver(m_window);
        m_game.setStep(Step.PLAYING);
    }

    public void pacManCreation(Integer gridSize)
    {
        m_game = m_factory.createPacMan(gridSize);
        m_window.setGame(m_game);
        m_game.addObserver(m_window);
        m_game.setStep(Step.PLACEMENT);
    }

    public void movePawn(Position target) {
        m_game.movePawn(target);
    }

    public void placeWall(Wall wall) {
        if (m_game.getStep() == Step.PLACEMENT) {
            // Before the game : initial wall of the Pac-Man mode, no pawn involved
            m_game.placeInitialWall(wall);
        } else {
            // During the game : the current player places a wall
            m_game.placeWall(wall);
        }
    }

    public void fixedPlacement() {
        m_game.placeFixeWalls();
    }

    public void randomPlacement() {
        m_game.placeRandomWalls();
    }

    public void startPacMan() {

        m_game.setStep(Step.PLAYING);
    }

    public void clearWalls() {
        m_game.clearWalls();
    }

    public void restart() {
        m_window.showConfigScreen();
    }

    public void quit() { System.exit(0); }
}

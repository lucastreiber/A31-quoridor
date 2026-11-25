package controller;

import model.*;

public class Controller implements GameObserver {

    private AppModel m_app;
    private Game m_game;
    private GameFactory m_factory;

    public Controller(AppModel app) {
        m_app = app;
        m_factory = new GameFactory();
    }

    public void classicCreation(Integer nbPlayer, Integer gridSize, Integer nbWalls, Boolean againstBot)
    {
        m_game = m_factory.createClassic(nbPlayer, gridSize, nbWalls, againstBot);
        m_game.addObserver(this);
        m_app.setGame(m_game);
        m_app.setStep(Step.PLAYING);
    }

    public void pacManCreation(Integer gridSize)
    {
        m_game = m_factory.createPacMan(gridSize);
        m_game.addObserver(this);
        m_app.setGame(m_game);
        m_app.setStep(Step.PLACEMENT);
    }

    public void movePawn(Position target) {
        m_app.getGame().movePawn(target);
    }

    public void placeWall(Wall wall) {
        m_app.getGame().placeWall(wall);
    }

    public void restart() {
        m_app.setStep(Step.CONFIG);
    }

    @Override
    public void updateGameOver() {
        m_app.setStep(Step.END);
    }

    @Override
    public void updateCurrentPawn(){}
}

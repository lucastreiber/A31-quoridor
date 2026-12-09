package controller;

import model.*;
import view.*;

import java.util.ArrayList;

public class Controller implements GameObserver {

    private Game m_game;
    private GameFactory m_factory;
    private InfoPanel m_infoPanel;
    private MainWindow m_window;

    public Controller() {
        m_factory = new GameFactory();
    }

    public void setWindow(MainWindow window) {
        m_window = window;
        ConfigScreen configScreen = new ConfigScreen(this);
        m_window.showScreen(configScreen);
    }

    public void classicCreation(Integer nbPlayer, Integer gridSize, Integer nbWalls, Boolean againstBot)
    {
        m_game = m_factory.createClassic(nbPlayer, gridSize, nbWalls, againstBot);
        m_game.addObserver(this);
        m_infoPanel = new ClassicInfoPanel();
        m_game.setStep(Step.PLAYING);
    }

    public void pacManCreation(Integer gridSize)
    {
        m_game = m_factory.createPacMan(gridSize);
        m_game.addObserver(this);
        m_infoPanel = new PacManInfoPanel();
        for(int i = 0; i < m_game.getNbSPG(); i++) {
            m_game.addSPGObserver(i, (SuperPacGumObserver) m_infoPanel);
        }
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
        ConfigScreen configScreen = new ConfigScreen(this);
        m_window.showScreen(configScreen);
    }

    public void quit() { System.exit(0); }

    public void updateCurrentPawn() {}

    public void updateStep(Step step) {
        switch (step) {
            case PLACEMENT -> {
                BoardPanel boardPanel = new BoardPanel(this);
                m_game.addBoardObserver(boardPanel);
                boardPanel.setGame(m_game);
                PlacementScreen placementScreen = new PlacementScreen(this, boardPanel);
                m_game.addBoardObserver(placementScreen);
                placementScreen.setGame(m_game);
                m_window.showScreen(placementScreen);
            }
            case PLAYING -> {
                BoardPanel boardPanel = new BoardPanel(this);
                m_game.addBoardObserver(boardPanel);
                m_game.addPawnObserver(boardPanel);
                m_game.addObserver(boardPanel);
                boardPanel.setGame(m_game);
                m_game.addPawnObserver(m_infoPanel);
                m_infoPanel.setGame(m_game);
                PlayingScreen playingScreen = new PlayingScreen(this, boardPanel, m_infoPanel);
                playingScreen.setGame(m_game);
                ArrayList<PawnView> pawnViews = boardPanel.getPawnsView();
                for (int i = 0; i < pawnViews.size(); i++) {
                    m_game.addPawnObserver(i, pawnViews.get(i));
                    m_game.addObserver(pawnViews.get(i));
                }
                ArrayList<SuperPacGumView> spgViews = boardPanel.getSPGView();
                for (int i = 0; i < spgViews.size(); i++) {
                    m_game.addSPGObserver(i, spgViews.get(i));
                }
                m_window.showScreen(playingScreen);
            }
            case END -> {
                EndScreen endScreen = new EndScreen(this);
                endScreen.setGame(m_game);
                m_window.showScreen(endScreen);
            }
        }
    }
}

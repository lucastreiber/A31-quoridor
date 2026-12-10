package controller;

import model.board.Position;
import model.board.Wall;
import model.game.Game;
import model.game.GameFactory;
import model.game.GameObserver;
import model.game.Step;
import model.superPacGum.SuperPacGumObserver;

import view.*;
import view.panel.infoPanel.ClassicInfoPanel;
import view.panel.infoPanel.InfoPanel;
import view.panel.infoPanel.PacManInfoPanel;
import view.panel.BoardPanel;
import view.screen.endScreen.ClassicEndScreen;
import view.screen.endScreen.EndScreen;
import view.screen.endScreen.PacManEndScreen;
import view.pawnView.PawnView;
import view.pawnView.PawnViewFactory;
import view.superPacGumView.SuperPacGumView;
import view.screen.ConfigScreen;
import view.screen.PlacementScreen;
import view.screen.PlayingScreen;

public class Controller implements GameObserver {

    private Game m_game;
    private GameFactory m_factory;
    private InfoPanel m_infoPanel;
    private EndScreen m_endScreen;
    private MainWindow m_window;
    private boolean m_needWallsPreview;
    private PawnViewFactory m_pawnFactory = new PawnViewFactory();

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
        m_endScreen = new ClassicEndScreen(this);
        m_needWallsPreview = true;
        m_game.setStep(Step.PLAYING);
    }

    public void pacManCreation(Integer gridSize)
    {
        m_game = m_factory.createPacMan(gridSize);
        m_game.addObserver(this);
        m_infoPanel = new PacManInfoPanel();
        m_endScreen = new PacManEndScreen(this);
        m_needWallsPreview = false;
        for(int i = 0; i < m_game.getNbSPG(); i++) {
            m_game.addSPGObserver(i, (SuperPacGumObserver) m_infoPanel);
        }
        m_game.setStep(Step.PLACEMENT);
    }

    public void movePawn(Position target) {
        m_game.movePawn(target);
    }

    public void placeWall(Wall wall) {
        if (m_game.getIsPlacement()) {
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

    public void updatePlacement() {
        BoardPanel boardPanel = new BoardPanel(this, true);
        m_game.addBoardObserver(boardPanel);
        boardPanel.setGame(m_game);
        createBoardViews(boardPanel);
        PlacementScreen placementScreen = new PlacementScreen(this, boardPanel);
        m_game.addBoardObserver(placementScreen);
        placementScreen.setGame(m_game);
        m_window.showScreen(placementScreen);
    }

    public void updatePlaying() {
        BoardPanel boardPanel = new BoardPanel(this, m_needWallsPreview);
        m_game.addBoardObserver(boardPanel);
        m_game.addPawnObserver(boardPanel);
        m_game.addObserver(boardPanel);
        boardPanel.setGame(m_game);
        m_game.addPawnObserver(m_infoPanel);
        m_infoPanel.setGame(m_game);
        PlayingScreen playingScreen = new PlayingScreen(this, boardPanel, m_infoPanel);
        playingScreen.setGame(m_game);
        createBoardViews(boardPanel);
        m_window.showScreen(playingScreen);
    }

    public void updateEnd() {
        m_endScreen.setGame(m_game);
        m_window.showScreen(m_endScreen);
    }

    private void createBoardViews(BoardPanel boardPanel) {
        ViewStyle.resetPawnStyles();
        for (int i = 0; i < m_game.getNbPawns(); i++) {
            PawnView pv = m_pawnFactory.create(m_game, m_game.getPawn(i), boardPanel);
            boardPanel.add(pv);
            m_game.addPawnObserver(i, pv);
            m_game.addObserver(pv);
        }
        for (int i = 0; i < m_game.getNbSPG(); i++) {
            SuperPacGumView spgv = new SuperPacGumView(m_game, m_game.getSPG(i), boardPanel);
            boardPanel.add(spgv);
            m_game.addSPGObserver(i, spgv);
        }
    }
}

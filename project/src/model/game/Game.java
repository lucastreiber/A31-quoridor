package model.game;

import model.board.Board;
import model.board.BoardObserver;
import model.board.Position;
import model.board.Wall;
import model.pawn.Location;
import model.pawn.Pawn;
import model.pawn.PawnObserver;
import model.superPacGum.SuperPacGum;
import model.superPacGum.SuperPacGumObserver;

import java.util.List;
import java.util.ArrayList;

public abstract class Game {

    private ArrayList<GameObserver> m_observers;
    protected Board m_board;
    protected ArrayList<Pawn> m_pawns;
    protected int m_currentPawnIndex;
    private int m_winnerIndex;
    private Step m_currentStep;
    private boolean m_over;

    protected Game(Integer gridSize) {
        m_observers = new ArrayList<>();
        m_board = new Board(gridSize);
        m_pawns = new ArrayList<>();
        m_currentPawnIndex = 0;
        m_over = false;
        m_winnerIndex = -1;
    }

    // This method is called by the controller when the user clicks a cell (or by the bot)
    public void movePawn(Position target) {
        if (m_over) {
            return;
        }
        Pawn pawn = getPawn(m_currentPawnIndex);
        // Different for each game mode
        if (!isValidMove(pawn, target)) {
            return;
        }
        pawn.moveTo(target);
        endTurn();
    }

    // This method is called by the controller when the user clicks a wall space
    public void placeWall(Wall wall) {
        if (m_over) {
            return;
        }
        Pawn pawn = getPawn(m_currentPawnIndex);
        // Different for each game mode
        if (!canPlaceWall(pawn, wall)) {
            return;
        }
        m_board.addWall(wall);
        // Different for each game mode : what happens once the wall is placed
        afterWallPlaced(pawn);
        endTurn();
    }

    // This method finishes the current turn
    public void endTurn() {
        // Different for each game mode
        verifyGameOver();
        if (m_over) {
            setStep(Step.END);
        } else {
            if(!canReplay()) {
                do {
                    getPawn(m_currentPawnIndex).setHasToPlay(false);
                    m_currentPawnIndex = (m_currentPawnIndex + 1) % getNbPawns();
                    getPawn(m_currentPawnIndex).setHasToPlay(true);
                } while(!canPlay(m_currentPawnIndex));
            }
            notifyCurrentPawn();
        }
    }

    // This method sets the winner of the game
    protected void setWinner(int pawnIndex) {
        m_over = true;
        m_winnerIndex = pawnIndex;
    }

    // This method changes the current Step of the game
    public void setStep(Step step)
    {
        m_currentStep = step;
        switch(step) {
            case PLACEMENT -> {
                notifyObserversPlacement();
            }
            case PLAYING -> {
                notifyObserversPlaying();
            }
            case END -> {
                notifyObserversEnd();
            }
        }
    }

    // This method is different for each game mode
    protected abstract void verifyGameOver();

    // This method checks whether a move is valid
    protected boolean isValidMove(Pawn pawn, Position newPos) {
        return getPossibleMoves(pawn.getPosition()).contains(newPos);
    }

    // This method returns the possible positions that can be reached from the "current" position
    public ArrayList<Position> getPossibleMoves(Position current){
        ArrayList<Position> posPawn = new ArrayList<>();
        for(Pawn p : m_pawns){
            posPawn.add(new Position(p.getPosition()));
        }
        return m_board.posPossible(new Position(current), posPawn);
    }

    // This method clears the walls of the game
    public void clearWalls() {
        m_board.clearWalls();
    }

    private void notifyObserversPlacement()
    {
        // We loop over a copy : an observer may subscribe while being notified
        for (GameObserver o : new ArrayList<>(m_observers)) {
            o.updatePlacement();
        }
    }

    private void notifyObserversPlaying()
    {
        // We loop over a copy : an observer may subscribe while being notified
        for (GameObserver o : new ArrayList<>(m_observers)) {
            o.updatePlaying();
        }
    }

    private void notifyObserversEnd()
    {
        // We loop over a copy : an observer may subscribe while being notified
        for (GameObserver o : new ArrayList<>(m_observers)) {
            o.updateEnd();
        }
    }

    private void notifyCurrentPawn() {
        for (GameObserver o : m_observers) {
            o.updateCurrentPawn();
        }
    }

    public void addSPGObserver(int index, SuperPacGumObserver o) {}

    public void addObserver(GameObserver e)
    {
        m_observers.add(e);
    }

    public void addBoardObserver(BoardObserver o) {
        m_board.addObserver(o);
    }

    public void addPawnObserver(PawnObserver o) {
        for (int i = 0; i < getNbPawns(); i++) {
            getPawn(i).addObserver(o);
        }
    }

    public boolean canPlaceWall(Pawn pawn, Wall wall) {
        return false;
    }

    public void placeInitialWall(Wall wall) {}

    public void placeFixeWalls() {}

    public void placeRandomWalls() {}

    protected void afterWallPlaced(Pawn pawn) { }

    public int getRemainingInitialWalls() {
        return 0;
    }

    protected boolean isValidWall(Wall wall) {return m_board.isValidWall(wall);}

    public int getNbWalls() {
        return m_board.getNbWalls();
    }

    public List<Wall> getWalls() {return m_board.getWalls();}

    public SuperPacGum getSPG(int index) {return null;}

    public int getNbSPG() {
        return 0;
    }

    public int getLives() {return 0;}

    public int getEatenGums() {return 0;}

    public int getNbPacManDeath() {return 0;}

    public boolean isPlacement() {
        return m_currentStep == Step.PLACEMENT ? true : false;
    }

    public boolean isPlaying() {
        return m_currentStep == Step.PLAYING ? true : false;
    }

    protected boolean canPlay(int index) {
        return true;
    }

    protected boolean canReplay() {return false;}

    protected Position getCurrentPawnPosition() {
        // We return a copy of the original Position to preserve the strong encapsulation
        return new Position(getPawn(m_currentPawnIndex).getPosition());
    }

    protected Location getCurrentPawnStartLocation() {
        return getPawn(m_currentPawnIndex).getStartLocation();
    }

    protected Location getPawnStartLocation(int index) {
        return getPawn(index).getStartLocation();
    }

    protected boolean hasPathToRow(Position start, int targetRow, Wall testWall) {
        return m_board.hasPathToRow(start, targetRow, testWall);
    }

    protected boolean hasPathToCol(Position start, int targetCol, Wall testWall) {
        return m_board.hasPathToCol(start, targetCol, testWall);
    }

    protected void addPawn(Pawn pawn) {m_pawns.add(pawn);}

    public int getBoardSize() {
        return m_board.getSize();
    }

    public Pawn getPawn(int index) {
        return m_pawns.get(index);
    }

    public int getNbPawns() {
        return m_pawns.size();
    }

    public Position getPawnPosition(int index) {
        // We return a copy of the original Position to preserve the strong encapsulation
        return new Position(getPawn(index).getPosition());
    }

    public int getCurrentPawnIndex() {
        return m_currentPawnIndex;
    }

    public int getWinnerIndex() {
        return m_winnerIndex;
    }
}

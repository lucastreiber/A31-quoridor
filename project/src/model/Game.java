package model;

import model.pawn.ClassicPawn;
import model.pawn.Pawn;
import model.pawn.PawnObserver;
import java.util.List;
import java.util.ArrayList;

public abstract class Game {

    private ArrayList<GameObserver> m_observers;
    private Board m_board;
    private ArrayList<Pawn> m_pawns;
    private int m_currentPawnIndex;
    private int m_winnerIndex;
    private boolean m_over;

    public Game(Integer gridSize) {
        m_observers = new ArrayList<>();
        m_board = new Board(gridSize);
        m_pawns = new ArrayList<>();
        m_currentPawnIndex = 0;
        // We add a classic pawn to the list for tests
        m_pawns.add(new ClassicPawn());
        m_over = false;
        m_winnerIndex = -1;
    }

    // Called by the controller when the user clicks a cell (or by the bot)
    public void movePawn(Position target) {
        if (m_over) {
            return;
        }
        Pawn pawn = m_pawns.get(m_currentPawnIndex);
        // Different for each game mode
        if (!isValidMove(pawn, target)) {
            return;
        }
        pawn.moveTo(target);
        endTurn();
    }

    public void placeWall(Wall wall) {
        if (m_over) {
            return;
        }
        Pawn pawn = m_pawns.get(m_currentPawnIndex);
        // Different for each game mode
        if (!canPlaceWall(pawn, wall)) {
            return;
        }
        m_board.addWall(wall);
        endTurn();
    }

    // Common end of every turn
    public void endTurn() {
        // Different for each game mode
        verifyGameOver();
        if (m_over) {
            notifyGameOver();
        } else {
            m_currentPawnIndex = (m_currentPawnIndex + 1) % m_pawns.size();
            notifyCurrentPawn();
        }
    }

    // Methods that are different for each game mode
    protected abstract void verifyGameOver();
    protected abstract boolean isValidMove(Pawn pawn, Position target);
    protected abstract boolean canPlaceWall(Pawn pawn, Wall wall);

    public void addObserver(GameObserver e)
    {
        m_observers.add(e);
    }

    public void addBoardObserver(BoardObserver o) {
        m_board.addObserver(o);
    }

    public void addPawnObserver(PawnObserver o) {
        for (Pawn pawn : m_pawns) {
            pawn.addObserver(o);
        }
    }

    private void notifyGameOver() {
        for (GameObserver o : m_observers) {
            o.updateGameOver();
        }
    }

    private void notifyCurrentPawn() {
        for (GameObserver o : m_observers) {
            o.updateCurrentPawn();
        }
    }

    public int getBoardSize() {
        return m_board.getSize();
    }

    public int getNbPawns() {
        return m_pawns.size();
    }

    public Position getPawnPosition(int index) {
        return m_pawns.get(index).getPosition();
    }

    public int getCurrentPawnIndex() {
        return m_currentPawnIndex;
    }

    public boolean isOver() {
        return m_over;
    }

    public int getWinnerIndex() {
        return m_winnerIndex;
    }

    public List<Wall> getWalls() {
        return m_board.getWalls();
    }

}

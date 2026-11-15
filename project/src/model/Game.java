package model;

import model.pawn.ClassicPawn;
import model.pawn.Pawn;
import model.pawn.PawnObserver;

import java.util.ArrayList;

public abstract class Game {

    private ArrayList<GameObserver> m_observers;
    private Board m_board;
    private ArrayList<Pawn> m_pawns;
    public Game() {
        m_observers = new ArrayList<>();
        m_board = new Board();
        m_pawns = new ArrayList<>();
        // We add a classic pawn to the list for tests
        m_pawns.add(new ClassicPawn());
    }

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

}

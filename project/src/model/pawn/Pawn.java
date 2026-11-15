package model.pawn;

import model.BoardObserver;

import java.util.ArrayList;

public abstract class Pawn {

    private ArrayList<PawnObserver> m_observers;

    public Pawn() {
        m_observers = new ArrayList<>();
    }

    public void addObserver(PawnObserver e)
    {
        m_observers.add(e);
    }
}

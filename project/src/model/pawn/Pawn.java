package model.pawn;

import model.BoardObserver;
import model.Position;

import java.util.ArrayList;

public abstract class Pawn {

    private ArrayList<PawnObserver> m_observers;

    public Pawn() {
        m_observers = new ArrayList<>();
    }

    public void moveTo(Position target) {
        //TODO
    }

    public Position getPosition() {
        //TODO
        return new Position(0,0);
    }

    public void addObserver(PawnObserver e)
    {
        m_observers.add(e);
    }
}

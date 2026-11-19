package model.pawn;

import model.BoardObserver;
import model.Location;
import model.Position;

import java.util.ArrayList;

import static model.Location.*;

public abstract class Pawn {

    private ArrayList<PawnObserver> m_observers;
    private Location m_startLocation;

    public Pawn() {
        m_observers = new ArrayList<>();
        m_startLocation = TOP;
    }

    public void moveTo(Position target) {
        //TODO
    }

    public Position getPosition() {
        //TODO
        return new Position(0,0);
    }

    public Location getStartLocation() {
        return m_startLocation;
    }

    public void addObserver(PawnObserver e)
    {
        m_observers.add(e);
    }
}

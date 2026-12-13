package model.pawn;

import model.board.Position;

import java.util.ArrayList;

public abstract class Pawn {

    private ArrayList<PawnObserver> m_observers;
    private final Location m_startLocation;
    private Position m_position;
    private final Position m_startPosition;
    private int m_nbMoves;
    private boolean m_hasToPlay;

    public Pawn(Position startPosition, Location startLocation) {
        m_observers = new ArrayList<>();
        m_startLocation = startLocation;
        m_startPosition = startPosition;
        m_position = startPosition;
        m_nbMoves = 0;
    }

    public void moveTo(Position target) {
        m_position = target;
        m_nbMoves++;
        notifyPawnMoved();
    }

    public Position getPosition() {
        return new Position(m_position);
    }

    public Location getStartLocation() {
        return m_startLocation;
    }

    public void addObserver(PawnObserver e)
    {
        m_observers.add(e);
    }

    private void notifyPawnMoved() {
        for (PawnObserver o : m_observers) {
            o.updatePawnMoved();
        }
    }

    protected void notifyPawnStats() {
        for (PawnObserver o : m_observers) {
            o.updatePawnStats();
        }
    }

    public int getNbMoves() {
        return m_nbMoves;
    }

    public abstract Skin getSkin();

    // These methods return 0 by default : a pawn has no walls (they are redefined in ClassicPawn)
    public int getRemainingWalls() { return 0; }
    public int getPlacedWalls()    { return 0; }

    public void resetPosition() {
        m_position = m_startPosition;
        notifyPawnMoved();
    }

    public boolean isEaten() {
        return false;
    }

    public void setHasToPlay(boolean bool) {
        m_hasToPlay = bool;
    }

    public boolean getHasToPlay() {
        return m_hasToPlay;
    }
}

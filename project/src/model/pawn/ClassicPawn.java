package model.pawn;

import model.Location;
import model.Position;
import model.Skin;

public class ClassicPawn extends Pawn{

    private int m_remainingWalls;
    private int m_placedWalls;

    public ClassicPawn(Position startPosition, Location startLocation, int nbWalls) {
        super(startPosition, startLocation);
        m_remainingWalls = nbWalls;
        m_placedWalls = 0;
    }

    public ClassicPawn(ClassicPawn other){
        super(other.getPosition(), other.getStartLocation());
        m_remainingWalls = other.m_remainingWalls;
        m_placedWalls = other.m_placedWalls;
    }

    @Override
    public int getRemainingWalls() {
        return m_remainingWalls;
    }

    public void useWall() {
        m_remainingWalls --;
        m_placedWalls ++;
        notifyPawnStats();
    }

    @Override
    public int getPlacedWalls() {
        return m_placedWalls;
    }

    @Override
    public Skin getSkin() {
        return Skin.CLASSIC_SKIN;
    }

    public ClassicPawn copy() {
        return new ClassicPawn(this);
    }
}

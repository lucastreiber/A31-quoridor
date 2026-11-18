package model;

public class Wall {

    private Position m_position;
    private Orientation m_orientation;
    public Wall(Position pos, Orientation ori) {
        m_position = pos;
        m_orientation = ori;
    }

    public Position getPosition() {
        return m_position;
    }

    public Orientation getOrientation() {
        return m_orientation;
    }
}

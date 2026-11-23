package model;

public class Wall {

    private Position m_position;
    private Orientation m_orientation;
    public Wall(Position pos, Orientation ori) {
        m_position = pos;
        m_orientation = ori;
    }

    public Wall(Wall other) {
        m_orientation = other.getOrientation();
        m_position = other.getPosition();
    }

    public Position getPosition() {
        return new Position(m_position);
    }

    public Orientation getOrientation() {
        return m_orientation;
    }
}

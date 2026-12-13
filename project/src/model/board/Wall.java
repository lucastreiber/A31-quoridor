package model.board;

public class Wall {

    private Position m_position;
    private Orientation m_orientation;
    public Wall(Position pos, Orientation ori) {
        m_position = pos;
        m_orientation = ori;
    }

    // This constructor creates a copy of the given wall
    public Wall(Wall other) {
        m_orientation = other.getOrientation();
        m_position = other.getPosition();
    }

    public Position getPosition() {
        return new Position(m_position);
    }

    public int getRow() {return m_position.getRow();}

    public int getCol() {return m_position.getCol();}

    public Orientation getOrientation() {
        return m_orientation;
    }
}

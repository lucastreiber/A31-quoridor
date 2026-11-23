package model;

public class SuperPacGum {

    private Position m_position;

    public SuperPacGum(Position pos) {
        m_position = pos;
    }

    public SuperPacGum(SuperPacGum other){
        m_position = new Position(other.getPosition());
    }

    public Position getPosition(){
        return m_position;
    }
}

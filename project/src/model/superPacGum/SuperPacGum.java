package model.superPacGum;

import model.board.Position;

import java.util.ArrayList;

public class SuperPacGum {

    private Position m_position;
    private ArrayList<SuperPacGumObserver> m_observers = new ArrayList<>();
    private boolean m_isEaten;

    public SuperPacGum(Position pos) {
        m_position = pos;
        m_isEaten = false;
    }

    public Position getPosition(){
        return m_position;
    }

    public void setEaten() {
        m_isEaten = true;
        notifySPGVisibility();
    }

    public boolean isEaten() {
        return m_isEaten;
    }

    public void addObserver(SuperPacGumObserver o) {
        m_observers.add(o);
    }

    private void notifySPGVisibility() {
        for (SuperPacGumObserver o : m_observers) {
            o.updateVisibility();
        }
    }
}

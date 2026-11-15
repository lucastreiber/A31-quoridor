package model;

import java.util.ArrayList;

public class Board {

    private ArrayList<BoardObserver> m_observers;
    public Board() {
        m_observers = new ArrayList<>();
    }

    public void addObserver(BoardObserver e)
    {
        m_observers.add(e);
    }
}

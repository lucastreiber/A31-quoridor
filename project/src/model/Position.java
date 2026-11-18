package model;

public class Position {

    private final int m_row;
    private final int m_col;

    public Position(int row, int col) {
        m_row = row;
        m_col = col;
    }

    public int getRow() {
        return m_row;
    }

    public int getCol() {
        return m_col;
    }
}

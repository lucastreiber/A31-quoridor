package model;

public final class Position {

    private final int m_row;
    private final int m_col;

    public Position(int row, int col) {
        m_row = row;
        m_col = col;
    }

    public Position(Position other) {
        m_row = other.getRow();
        m_col = other.getCol();
    }

    public boolean isNeighbour(Position target) {
        int targetRow = target.getRow();
        int targetCol = target.getCol();
        boolean sameRow = m_row == targetRow && (m_col + 1 == targetCol || m_col - 1 == targetCol);
        boolean sameCol = m_col == targetCol && (m_row + 1 == targetRow || m_row - 1 == targetRow);
        return sameRow || sameCol;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Position other = (Position)o;
        return m_row == other.m_row && m_col == other.m_col;
    }

    public int getRow() {
        return m_row;
    }

    public int getCol() {
        return m_col;
    }
}

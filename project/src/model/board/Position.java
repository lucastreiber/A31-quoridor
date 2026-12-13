package model.board;

public final class Position {

    private final int m_row;
    private final int m_col;

    public Position(int row, int col) {
        m_row = row;
        m_col = col;
    }

    // This constructor creates a copy of the given position
    public Position(Position other) {
        m_row = other.getRow();
        m_col = other.getCol();
    }

    public boolean isOnTheSameRow(Position other){
        return this.getRow() == other.getRow();
    }

    public boolean isOnTheSameCol(Position other){
        return this.getCol() == other.getCol();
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

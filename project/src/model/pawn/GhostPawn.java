package model.pawn;

import model.board.Position;

public class GhostPawn extends Pawn {

    private boolean m_isEaten;

    public GhostPawn(Position startPosition, Location startLocation) {
        super(startPosition, startLocation);
        m_isEaten = false;
    }

    @Override
    public Skin getSkin() {
        return Skin.GHOST_SKIN;
    }

    public void setEaten() {
        m_isEaten = true;
        notifyPawnStats();
    }

    @Override
    public boolean isEaten() {
        return m_isEaten;
    }

    @Override
    public void resetPosition() {
        m_isEaten = false;
        super.resetPosition();
    }
}

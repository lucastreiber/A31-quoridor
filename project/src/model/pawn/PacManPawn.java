package model.pawn;

import model.board.Position;

public class PacManPawn extends Pawn {
    private static final int INITIAL_LIFE_NUMBER = 3;
    private int m_lifes;

    public PacManPawn(Position startPosition, Location startLocation) {
        super(startPosition, startLocation);
        m_lifes = INITIAL_LIFE_NUMBER;
    }

    public int getLifes(){
        return m_lifes;
    }

    public int getNbDeath() {
        return INITIAL_LIFE_NUMBER - m_lifes;
    }

    @Override
    public Skin getSkin() {
        return Skin.PACMAN_SKIN;
    }

    public void loseLife() {
        m_lifes--;
        notifyPawnStats();
    }
}

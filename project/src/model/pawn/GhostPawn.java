package model.pawn;

import model.Location;
import model.Position;
import model.Skin;

import java.awt.*;

public class GhostPawn extends Pawn {

    private boolean m_isEaten;
    private Image m_icon;

    public GhostPawn(Position startPosition, Location startLocation) {
        super(startPosition, startLocation);
        m_isEaten = false;
    }

    public GhostPawn(GhostPawn other){
        super(other.getPosition(),other.getStartLocation());
        m_isEaten = other.isEaten();
    }

    @Override
    public Skin getSkin() {
        return Skin.GHOST_SKIN;
    }

    public GhostPawn copy() {
        return new GhostPawn(this);
    }

    @Override
    public boolean isGhost() { return true; }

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

    @Override
    public void setIcon(Image image) {
        m_icon = image;
    }

    @Override
    public Image getIcon() {
        return m_icon;
    }
}

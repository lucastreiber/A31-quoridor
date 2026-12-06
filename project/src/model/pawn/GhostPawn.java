package model.pawn;

import model.Location;
import model.Position;
import model.Skin;

public class GhostPawn extends Pawn {

    public GhostPawn(Position startPosition, Location startLocation) {
        super(startPosition, startLocation);
    }

    public GhostPawn(GhostPawn other){
        super(other.getPosition(),other.getStartLocation());
    }

    @Override
    public Skin getSkin() {
        return Skin.GHOST_SKIN;
    }

    public GhostPawn copy() {
        return new GhostPawn(this);
    }
}

package model.pawn;

import model.Location;
import model.Position;
import model.Skin;

public class GhostPawn extends Pawn {

    public GhostPawn(Position startPosition, Location startLocation) {
        super(startPosition, startLocation);
    }

    @Override
    public Skin getSkin() {
        return Skin.GHOST_SKIN;
    }
}

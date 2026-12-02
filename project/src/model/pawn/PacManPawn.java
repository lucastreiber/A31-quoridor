package model.pawn;

import model.Location;
import model.Position;
import model.Skin;

public class PacManPawn extends Pawn {

    public PacManPawn(Position startPosition, Location startLocation) {
        super(startPosition, startLocation);
    }

    @Override
    public Skin getSkin() {
        return Skin.PACMAN_SKIN;
    }
}

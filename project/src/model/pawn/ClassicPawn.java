package model.pawn;

import model.Location;
import model.Position;

public class ClassicPawn extends Pawn{

    public ClassicPawn(Position startPosition, Location startLocation, int nbWalls) {
        super(startPosition, startLocation);
    }

    public int getRemainingWalls() {
        return 0;
    }
}

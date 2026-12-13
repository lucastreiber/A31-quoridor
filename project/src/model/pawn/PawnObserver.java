package model.pawn;

public interface PawnObserver {

    // This method is triggered when the pawn moves to another tile (or goes back to its start position)
    void updatePawnMoved();
    // This method is triggered when the stats of the pawn change (wall placed, life lost, ghost eaten)
    void updatePawnStats();
}

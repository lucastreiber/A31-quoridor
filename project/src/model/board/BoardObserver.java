package model.board;

public interface BoardObserver {
    void updateWallPlaced(Wall wall);
    void updateWallsCleared();
}

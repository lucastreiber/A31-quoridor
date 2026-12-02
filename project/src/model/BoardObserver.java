package model;

public interface BoardObserver {
    void updateWallPlaced(Wall wall);
    void updateWallsCleared();
}

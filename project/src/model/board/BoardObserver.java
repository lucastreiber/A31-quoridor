package model.board;

public interface BoardObserver {
    // This method is triggered when a Wall was just placed
    void updateWallPlaced(Wall wall);
    // This method is triggered when the walls were cleared
    void updateWallsCleared();
}

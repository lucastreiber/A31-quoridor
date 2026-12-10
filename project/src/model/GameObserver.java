package model;

public interface GameObserver {
    void updateCurrentPawn();
    void updatePlacement();
    void updatePlaying();
    void updateEnd();
}

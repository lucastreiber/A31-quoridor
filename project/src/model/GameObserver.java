package model;

public interface GameObserver {
    void updateCurrentPawn();
    void updateStep(Step step);
}

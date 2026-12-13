package model.game;

public interface GameObserver {
    // This method is triggered at the end of a turn, when the next pawn has to play
    void updateCurrentPawn();
    // This method is triggered when the game goes into the placement step
    void updatePlacement();
    // This method is triggered when the game goes into the playing step
    void updatePlaying();
    // This method is triggered when the game is over
    void updateEnd();
}

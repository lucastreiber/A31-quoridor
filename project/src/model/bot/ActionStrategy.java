package model.bot;

import model.game.Game;

// An action the bot can do during its turn
public interface ActionStrategy {
    // This method plays the action for the current pawn of the game.
    // It returns false if the action is impossible
    boolean play(Game game);
}

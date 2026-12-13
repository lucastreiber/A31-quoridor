package model.bot;

import model.game.Game;

import java.util.Random;

public class Bot {

    private ActionStrategy m_strategy;
    private Random m_random;

    public Bot() {
        m_random = new Random();
    }

    public void play(Game game) {
        // One chance out of two for each action
        if (m_random.nextBoolean()) {
            m_strategy = new MovePawn();
        } else {
            m_strategy = new PlaceWall();
        }

        // No wall left or no valid wall : the bot moves instead
        if (!m_strategy.play(game)) {
            m_strategy = new MovePawn();
            m_strategy.play(game);
        }
    }
}

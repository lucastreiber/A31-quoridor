package model;

public class GameFactory {

    public GameFactory() {}

    public Game createClassic()
    {
        return new ClassicGame();
    }

    public Game createPacMan()
    {
        return new PacManGame();
    }
}

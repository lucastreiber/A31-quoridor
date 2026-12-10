package model.game;

public class GameFactory {

    public GameFactory() {}

    public Game createClassic(Integer nbPlayer, Integer gridSize, Integer nbWalls, Boolean againstBot)
    {
        return new ClassicGame(nbPlayer, gridSize, nbWalls, againstBot);
    }

    public Game createPacMan(Integer gridSize)
    {
        return new PacManGame(gridSize);
    }
}

package model.game;

import model.board.Position;
import model.board.Wall;
import model.bot.Bot;
import model.pawn.ClassicPawn;
import model.pawn.Location;
import model.pawn.Pawn;

public class ClassicGame extends Game {

    // The computer player, null when two humans play
    private Bot m_bot;
    // Against the bot, the human is the first pawn and the bot the second one
    private static final int BOT_INDEX = 1;

    public ClassicGame(Integer nbPlayers, Integer gridSize, Integer nbWalls, Boolean againstBot){
        super(gridSize);
        if (againstBot) {
            m_bot = new Bot();
        }
        int last = gridSize - 1;
        int middle = gridSize / 2;

        // Each pawn starts in the middle of its side, and must reach the opposite side
        addPawn(new ClassicPawn(new Position(0, middle), Location.TOP, nbWalls));
        if (nbPlayers == 4) {
            addPawn(new ClassicPawn(new Position(middle, 0), Location.LEFT, nbWalls));
        }
        addPawn(new ClassicPawn(new Position(last, middle), Location.BOTTOM, nbWalls));
        if (nbPlayers == 4) {
            addPawn(new ClassicPawn(new Position(middle, last), Location.RIGHT, nbWalls));
        }
        m_pawns.getFirst().setHasToPlay(true);
    }

    // This method checks whether the game is finished
    protected void verifyGameOver() {
        if (hasReachedGoal(getCurrentPawnPosition(), getCurrentPawnStartLocation())) {
            setWinner(getCurrentPawnIndex());
        }
    }

    // This method checks whether a pawn can place a wall
    @Override
    public boolean canPlaceWall(Pawn pawn, Wall wall) {
        // The pawn must still have walls
        if (pawn.getRemainingWalls() == 0) {
            return false;
        }
        // The wall must be inside the grid, without overlapping or crossing another wall
        if (!isValidWall(wall)) {
            return false;
        }
        // Every pawn must still be able to reach its goal with this new wall
        for (int i = 0; i < getNbPawns(); i++) {
            if (!hasPathToGoal(i, wall)) {
                return false;
            }
        }
        return true;
    }

    // This method checks whether the "pos" Position is the goal position for the "start" Location
    private boolean hasReachedGoal(Position pos, Location start) {
        int last = getBoardSize() - 1;
        switch (start) {
            case TOP: return pos.getRow() == last;
            case BOTTOM: return pos.getRow() == 0;
            case LEFT: return pos.getCol() == last;
            case RIGHT: return pos.getCol() == 0;
            default: return false;
        }
    }

    // This method checks whether a pawn can still reach its destination even if the "testWall" is placed
     private boolean hasPathToGoal(int pawnIndex, Wall testWall) {
        Position startPos = getPawnPosition(pawnIndex);
        Location startLoc = getPawnStartLocation(pawnIndex);
        int last = getBoardSize() - 1;
        switch (startLoc) {
            case TOP:
                return hasPathToRow(startPos, last, testWall);
            case BOTTOM:
                return hasPathToRow(startPos, 0, testWall);
            case LEFT:
                return hasPathToCol(startPos, last, testWall);
            case RIGHT:
                return hasPathToCol(startPos, 0, testWall);
            default:
                return false;
        }
    }

    // This method answers the question: What happens after a wall is placed ?
    @Override
    protected void afterWallPlaced(Pawn pawn) {
        ((ClassicPawn)pawn).useWall();
    }

    // This method finishes the current turn
    @Override
    protected void endTurn() {
        super.endTurn();
        // If the game goes on and it is now the bot's turn, it plays immediately
        if (m_bot != null && getWinnerIndex() == -1 && getCurrentPawnIndex() == BOT_INDEX) {
            m_bot.play(this);
        }
    }
}

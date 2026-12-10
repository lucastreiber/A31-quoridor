package model.game;

import model.board.Orientation;
import model.board.Position;
import model.board.Wall;
import model.pawn.GhostPawn;
import model.pawn.Location;
import model.pawn.PacManPawn;
import model.pawn.Pawn;
import model.superPacGum.SuperPacGum;
import model.superPacGum.SuperPacGumObserver;

import java.util.Random;

import java.util.ArrayList;

public class PacManGame extends Game {

    private static final int INITIAL_PACGUM_NUMBER = 4;
    private ArrayList<SuperPacGum> m_listSuperPacGum;
    private PacManPawn m_pacManPawn;
    private Turn m_turn;
    private boolean m_pacGumEat;
    private int m_pacManRemainingStep;
    private int m_ghostRemainingStep;
    private boolean m_boostNextTurn;

    private static final int NB_WALLS = 6;
    private int m_gridSize;

    public PacManGame(Integer gridSize){
        super(gridSize);
        m_listSuperPacGum = new ArrayList<SuperPacGum>();
        m_listSuperPacGum.add(new SuperPacGum(new Position(1,1)));
        m_listSuperPacGum.add(new SuperPacGum(new Position(1, super.getBoardSize()-2)));
        m_listSuperPacGum.add(new SuperPacGum(new Position(super.getBoardSize()-2,1)));
        m_listSuperPacGum.add(new SuperPacGum(new Position(super.getBoardSize()-2, super.getBoardSize()-2)));
        m_pacGumEat = false;
        m_turn = Turn.PACMAN;

        m_gridSize = gridSize;
        int last = gridSize - 1;
        int middle = gridSize / 2;

        m_pacManPawn = new PacManPawn(new Position(middle, middle), null);

        addPawn(new GhostPawn(new Position(last, middle), Location.BOTTOM));   // red ghost
        addPawn(new GhostPawn(new Position(middle, last), Location.RIGHT));    // pink ghost
        addPawn(new GhostPawn(new Position(middle, 0), Location.LEFT));        // cyan ghost
        addPawn(new GhostPawn(new Position(0, middle), Location.TOP));         // orange ghost

        getPawn(m_currentPawnIndex).setHasToPlay(true);

        m_pacManRemainingStep = 2;
        m_ghostRemainingStep = 0;
    }

    protected void verifyGameOver() {
        if(isGhostWinner()){
            setWinner(0);               // 0 dit que les fantômes ont gagné
        }else if(isPacManWinner()){
            setWinner(1);               // 1 dit que pacman a gagné
        }
    }

    @Override
    protected boolean canReplay() {
        return (m_turn == Turn.PACMAN && m_pacManRemainingStep > 0) || m_boostNextTurn;
    }

    public ArrayList<Pawn> getAllPawn(){
        ArrayList<Pawn> allPawn = new ArrayList<Pawn>();
        allPawn.add(m_pacManPawn.copy());
        for(Pawn p : m_pawns){
            allPawn.add(p.copy());
        }
        return allPawn;
    }

    @Override
    public Position getSPGPosition(int index) {
        return m_listSuperPacGum.get(index).getPosition();
    }

    @Override
    public SuperPacGum getSPG(int index) {
        return m_listSuperPacGum.get(index);
    }

    @Override
    public int getRemainingInitialWalls() {
        return NB_WALLS - getNbWalls();
    }

    @Override
    public boolean isValidWall(Wall wall){
        if(m_board.isValidWall(wall)){
            //For each super pacgum, we check whether a path exists between it and Pac-Man.
            for(SuperPacGum spg : m_listSuperPacGum) {
                if (!m_board.hasPathToPos(spg.getPosition(), m_pacManPawn.getPosition(), wall)) {
                    return false;
                }
            }
            //For each ghost, we check whether a path exists between it and Pac-Man.
            for(Pawn ghost : m_pawns) {
                if (!m_board.hasPathToPos(ghost.getPosition(), m_pacManPawn.getPosition(), wall)) {
                    return false;
                }
            }
        }else {
            return false;
        }

        return true;
    }

    @Override
    public void placeInitialWall(Wall wall) {
        if (getRemainingInitialWalls() > 0 && isValidWall(wall)) {
            m_board.addWall(wall);
        }
    }

    @Override
    public void placeFixeWalls() {
        clearWalls();
        // The walls are always centered around Pac-Man. offset = 0 in 9x9, 1 in 11x11
        int offset = (getBoardSize() - 9) / 2;

        Wall wall1 = new Wall(new Position(2 + offset,1 + offset),Orientation.HORIZONTAL);
        Wall wall2 = new Wall(new Position(1 + offset,4 + offset),Orientation.VERTICAL);
        Wall wall3 = new Wall(new Position(3 + offset,6 + offset),Orientation.HORIZONTAL);
        Wall wall4 = new Wall(new Position(5 + offset,1 + offset),Orientation.VERTICAL);
        Wall wall5 = new Wall(new Position(6 + offset,6 + offset),Orientation.VERTICAL);
        Wall wall6 = new Wall(new Position(7 + offset,2 + offset),Orientation.HORIZONTAL);
        m_board.addWall(wall1);
        m_board.addWall(wall2);
        m_board.addWall(wall3);
        m_board.addWall(wall4);
        m_board.addWall(wall5);
        m_board.addWall(wall6);
    }

    @Override
    public void placeRandomWalls() {
        Random random = new Random();

        // We draw walls until we have NB_WALLS valid ones
        while (getNbWalls() < NB_WALLS) {
            // A wall covers 2 tiles : row and col go from 0 to gridSize - 2
            int row = random.nextInt(getBoardSize() - 1);
            int col = random.nextInt(getBoardSize() - 1);

            // One chance out of two for each orientation
            Orientation orientation;
            if (random.nextBoolean()) {
                orientation = Orientation.HORIZONTAL;
            } else {
                orientation = Orientation.VERTICAL;
            }

            Wall wall = new Wall(new Position(row, col), orientation);
            // We keep the wall only if it does not overlap or cross another one
            if (isValidWall(wall)) {
                m_board.addWall(wall);
            }
        }
    }

    @Override
    public ArrayList<Position> getPossibleMoves(Position current){
        ArrayList<Position> positions = new ArrayList<Position>();
        if(m_turn == Turn.GHOST) {
            for(Pawn p : m_pawns){
                if (!p.isEaten()) {
                    positions.add(new Position(p.getPosition()));
                }
            }
            for (SuperPacGum spg : m_listSuperPacGum) {
                if (!spg.isEaten()) {
                    positions.add(new Position(spg.getPosition()));
                }
            }
        }
        return m_board.posPossible(new Position(current), positions);
    }

    public void resetRound() {
        for (int i = 0; i < getNbPawns(); i++) {
            getPawn(i).resetPosition();
        }
        m_pacGumEat = false;
    }

    public boolean isPacManWinner(){
        return getEatenGums() == INITIAL_PACGUM_NUMBER;
    }

    public boolean isGhostWinner(){
        return getLives() == 0;
    }

    public ArrayList<SuperPacGum> getListSuperPacGum(){
        ArrayList<SuperPacGum> copy = new ArrayList<SuperPacGum>();
        for(SuperPacGum superPacGum : m_listSuperPacGum){
            copy.add(new SuperPacGum(superPacGum));
        }

        return copy;
    }

    @Override
    public int getLives(){
        return m_pacManPawn.getLifes();
    }

    @Override
    public int getNbPacManDeath() {
        return m_pacManPawn.getNbDeath();
    }

    @Override
    public int getEatenGums(){
        int nb = 0;
        for (SuperPacGum spg : m_listSuperPacGum) {
            if (spg.isEaten()) {
                nb++;
            }
        }
        return nb;
    }

    @Override
    public Pawn getPawn(int index) {
        if (index == 0) {
            return m_pacManPawn;
        }
        return m_pawns.get(index - 1);
    }

    @Override
    public int getNbSPG() {
        return INITIAL_PACGUM_NUMBER;
    }

    @Override
    public void addSPGObserver(int index, SuperPacGumObserver o) {
        m_listSuperPacGum.get(index).addObserver(o);
    }

    @Override
    public boolean isSPGEaten(int index) {
        return m_listSuperPacGum.get(index).isEaten();
    }

    public boolean isGhostOnPacMan() {
        for (Pawn ghost : m_pawns) {
            if (!ghost.isEaten() && ghost.getPosition().equals(m_pacManPawn.getPosition())) {
                return true;
            }
        }
        return false;
    }

    public boolean justAtePacGum() {
        Position pac = m_pacManPawn.getPosition();
        for (int i = 0; i < m_listSuperPacGum.size(); i++) {
            SuperPacGum spg = m_listSuperPacGum.get(i);
            if(!spg.isEaten())
            {
                if(spg.getPosition().equals(pac)) {
                    spg.setEaten();
                    return true;
                }
            }
        }
        return false;
    }

    public void updateGhostsLives() {
        Position pac = m_pacManPawn.getPosition();
        for (Pawn ghost : m_pawns) {
            if (ghost.getPosition().equals(pac)) {
                ((GhostPawn)ghost).setEaten();
            }
        }
    }

    @Override
    protected boolean canPlay(int index) {
        return !getPawn(index).isEaten();
    }

    @Override
    public void endTurn() {
        if (isGhostOnPacMan() && !m_pacGumEat) {
            m_ghostRemainingStep = 1;
            // A ghost caught Pac-Man
            m_pacManPawn.loseLife();
            if (getLives() > 0) {
                resetRound();
            }
        }
        if (m_turn == Turn.PACMAN) {
            // Pac-Man just played
            m_pacManRemainingStep --;
            if (m_pacGumEat) {
                // Pac-Man is boosted, if he is on a ghost tile, he eat it
                updateGhostsLives();
            }
            if (justAtePacGum()) {
                // The boosted move is coming next turn
                m_boostNextTurn = true;
                m_pacManRemainingStep = 0;
            }
            if (m_pacManRemainingStep == 0) {
                // End of PacMan turn = end of boost
                m_pacGumEat = false;
            }
        } else{
            m_ghostRemainingStep--;
            if(m_ghostRemainingStep > 0) {
                m_currentPawnIndex--;
            }
        }
        super.endTurn();
        m_turn = (getCurrentPawnIndex() == 0) ? Turn.PACMAN : Turn.GHOST;
        // Begining of a new PacMan turn
        if (m_turn == Turn.PACMAN && m_pacManRemainingStep == 0) {
            m_pacGumEat = m_boostNextTurn;
            m_boostNextTurn = false;
            m_pacManRemainingStep = m_pacGumEat ? 3 : 2;
        }else if (m_turn == Turn.GHOST && m_ghostRemainingStep == 0) {
            // Début du tour d'un fantôme : il n'a pas encore bougé
            boolean seePacMan = m_board.lineOfSight(m_pacManPawn.getPosition(), getCurrentPawnPosition());
            m_ghostRemainingStep = seePacMan ? 2 : 1;
        }

    }
}
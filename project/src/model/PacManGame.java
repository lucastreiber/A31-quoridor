package model;

import model.pawn.PacManPawn;
import model.pawn.ClassicPawn;
import model.pawn.GhostPawn;
import model.pawn.PacManPawn;
import model.pawn.Pawn;
import java.util.Random;

import java.util.ArrayList;
import java.util.List;

public class PacManGame extends Game {

    private static final int INITIAL_PACGUM_NUMBER = 4;
    private ArrayList<SuperPacGum> m_listSuperPacGum;
    private PacManPawn m_pacManPawn;
    private Turn m_turn;
    private boolean m_pacGumEat;

    private static final int NB_WALLS = 6;
    private int m_gridSize;

    public PacManGame(Integer gridSize){
        super(gridSize);
        m_listSuperPacGum = new ArrayList<SuperPacGum>();
        m_listSuperPacGum.add(new SuperPacGum(new Position(1,1)));
        m_listSuperPacGum.add(new SuperPacGum(new Position(1, super.getBoardSize()-2)));
        m_listSuperPacGum.add(new SuperPacGum(new Position(super.getBoardSize()-2,1)));
        m_listSuperPacGum.add(new SuperPacGum(new Position(super.getBoardSize()-2, super.getBoardSize()-2)));
        m_turn = Turn.PACMAN;
        m_pacGumEat = false;
        m_gridSize = gridSize;
        int last = gridSize - 1;
        int middle = gridSize / 2;

        addPawn(new PacManPawn(new Position(middle, middle), null));
        addPawn(new GhostPawn(new Position(last, middle), Location.BOTTOM));   // red ghost
        addPawn(new GhostPawn(new Position(middle, last), Location.RIGHT));    // pink ghost
        addPawn(new GhostPawn(new Position(middle, 0), Location.LEFT));        // cyan ghost
        addPawn(new GhostPawn(new Position(0, middle), Location.TOP));         // orange ghost
    }

    protected void verifyGameOver() {
        if(isGhostWinner()){
            setWinner(0);               // 0 dit que les fantômes ont gagné
        }else if(isPacManWinner()){
            setWinner(1);               // 1 dit que pacman a gagné
        }
    }

    //Pas fini il faut encore voir s'il y a des murs sur le chemin
    protected boolean isValidMove(Pawn pawn, Position newPos) {
        Position currentPos = pawn.getPosition();
        int distanceMovable = 2;
        if(m_turn == Turn.GHOST){
            Position pacmanPos = m_pacManPawn.getPosition();
            if(!super.m_board.lineOfSight(pacmanPos, currentPos)){
                distanceMovable = 1;
            }
        }else if(m_turn == Turn.PACMAN){
            if(m_pacGumEat){
                distanceMovable = 3;
            }
        }
        return true;
    }


    @Override
    public int getRemainingInitialWalls() {
        return NB_WALLS - getNbWalls();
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

    protected void afterMove(Pawn pawn){

    }

    public void resetRound(){

    }

    public void placeStarterWalls(){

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

    public int getLives(){
        return m_pacManPawn.getLifes();
    }

    public int getEatenGums(){
        return INITIAL_PACGUM_NUMBER - m_listSuperPacGum.size();
    }
}
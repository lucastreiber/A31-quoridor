package model;

import model.pawn.PacManPawn;
import model.pawn.Pawn;

import java.util.ArrayList;
import java.util.List;

public class PacManGame extends Game {

    private static final int INITIAL_PACGUM_NUMBER = 4;
    private ArrayList<SuperPacGum> m_listSuperPacGum;
    private PacManPawn m_pacManPawn;
    private Turn m_turn;

    public PacManGame(Integer gridSize){
        super(gridSize);
        m_listSuperPacGum = new ArrayList<SuperPacGum>();
        m_listSuperPacGum.add(new SuperPacGum(new Position(1,1)));
        m_listSuperPacGum.add(new SuperPacGum(new Position(1, super.getBoardSize()-2)));
        m_listSuperPacGum.add(new SuperPacGum(new Position(super.getBoardSize()-2,1)));
        m_listSuperPacGum.add(new SuperPacGum(new Position(super.getBoardSize()-2, super.getBoardSize()-2)));
        m_turn = Turn.PACMAN;
    }

    protected void verifyGameOver() {
        if(isGhostWinner()){
            setWinner(0);               // 0 dit que les fantômes ont gagné
        }else if(isPacManWinner()){
            setWinner(1);               // 1 dit que pacman a gagné
        }
    }

    protected boolean isValidMove(Pawn pawn, Position pos) {
        if(m_turn == Turn.GHOST){

        }else if(m_turn == Turn.PACMAN){

        }
    }

    protected boolean canPlaceWall(Pawn pawn, Wall wall) {
        return false;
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
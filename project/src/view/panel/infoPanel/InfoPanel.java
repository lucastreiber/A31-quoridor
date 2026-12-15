package view.panel.infoPanel;

import model.game.Game;
import model.pawn.Pawn;
import model.pawn.PawnObserver;

import javax.swing.*;

public abstract class InfoPanel extends JPanel implements PawnObserver {

    protected Game m_game;

    public InfoPanel() {
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
    }

    // This method links the panel to the game and builds its content
    public abstract void setGame(Game game);

    // This method updates the labels with the current state of the game
    protected abstract void refresh();

    // This method adds the stats of a pawn to the panel (nothing by default)
    public PawnObserver addPawn(Pawn pawn) {return null;}

    // This method is triggered when the pawn moves to another tile (or goes back to its start position)
    public void updatePawnMoved() {refresh();}
    // This method is triggered when the stats of the pawn change (wall placed, life lost, ghost eaten)
    public void updatePawnStats() {refresh();}
}


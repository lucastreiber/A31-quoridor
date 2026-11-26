package view;

import controller.Controller;
import model.*;
import model.pawn.PawnObserver;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class BoardPanel extends JPanel implements BoardObserver, PawnObserver, GameObserver {

    // Size of a tile
    private static final int CELL = 50;
    // Space between two tiles, where the walls are drawn
    private static final int GAP = 10;
    // Margin top
    private static final int MARGIN = 50;
    // One colour per player
    private static final Color[] PAWN_COLORS = {Color.RED, Color.GREEN, Color.BLUE, Color.YELLOW};

    private Game m_game;
    private Controller m_controller;

    public BoardPanel(Controller controller) {
        m_controller = controller;

        // We listen to the clicks on the board
        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                handleClick(e.getX(), e.getY());
            }
        });
    }

    // This method converts the click (in pixels) into a tile or a wall space,
    // then asks the controller to move the pawn or to place a wall
    private void handleClick(int x, int y) {
        if (m_game == null || x < MARGIN || y < MARGIN) {
            return;
        }
        int step = CELL + GAP;
        int col = (x - MARGIN) / step;
        int row = (y - MARGIN) / step;

        // Is the click in the space to the right of a tile, or below a tile ?
        boolean inGapX = (x - MARGIN) % step >= CELL;
        boolean inGapY = (y - MARGIN) % step >= CELL;

        int last = m_game.getBoardSize() - 1;
        if (row > last || col > last) {
            // outside the board
            return;
        }

        if (!inGapX && !inGapY) {
            // On a tile : move the pawn
            m_controller.movePawn(new Position(row, col));
        } else if (inGapY && !inGapX) {
            // Below a tile : horizontal wall under (row, col) and (row, col + 1)
            // On the last column, the wall is shifted left so that it stays on the board
            int wallCol = Math.min(col, last - 1);
            m_controller.placeWall(new Wall(new Position(row, wallCol), Orientation.HORIZONTAL));
        } else if (inGapX && !inGapY) {
            // To the right of a tile : vertical wall next to (row, col) and (row + 1, col)
            // On the last row, the wall is shifted up so that it stays on the board
            int wallRow = Math.min(row, last - 1);
            m_controller.placeWall(new Wall(new Position(wallRow, col), Orientation.VERTICAL));
        }
        // On an intersection (inGapX and inGapY) : we don't know the orientation, nothing happens
    }

    // This method is called by MainWindow when the game starts
    public void setGame(Game game) {
        m_game = game;
        game.addObserver(this);
        game.addBoardObserver(this);
        game.addPawnObserver(this);

        int n = game.getBoardSize();
        int side = n * CELL + (n - 1) * GAP + 2 * MARGIN;
        setPreferredSize(new Dimension(side, side));
        repaint();
    }

    // This method redefine the original paintComponent() method from JComponent, which is called by repaint
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (m_game == null) {
            return;
        }
        int n = m_game.getBoardSize();

        // We draw the tiles
        g.setColor(new Color(105, 133, 96));
        for (int row = 0; row < n; row++) {
            for (int col = 0; col < n; col++) {
                g.fillRect(x(col), y(row), CELL, CELL);
            }
        }

        // We draw the walls
        g.setColor(new Color(64, 50, 13));
        for (Wall wall : m_game.getWalls()) {
            Position p = wall.getPosition();
            if (wall.getOrientation() == Orientation.HORIZONTAL) {
                // Below the tiles (row, col) and (row, col + 1)
                g.fillRect(x(p.getCol()), y(p.getRow()) + CELL, 2 * CELL + GAP, GAP);
            } else {
                // To the right of the tiles (row, col) and (row + 1, col)
                g.fillRect(x(p.getCol()) + CELL, y(p.getRow()), GAP, 2 * CELL + GAP);
            }
        }

        // We draw the pawns
        for (int i = 0; i < m_game.getNbPawns(); i++) {
            Position p = m_game.getPawnPosition(i);
            int px = x(p.getCol()) + 8;
            int py = y(p.getRow()) + 8;
            int size = CELL - 16;

            g.setColor(PAWN_COLORS[i]);
            g.fillOval(px, py, size, size);

            // The pawn that has to play gets a thick black outline
            if (i == m_game.getCurrentPawnIndex()) {
                Graphics2D g2 = (Graphics2D)g;
                g2.setColor(Color.BLACK);
                g2.setStroke(new BasicStroke(3));
                g2.drawOval(px, py, size, size);
                // Back to the normal thickness
                g2.setStroke(new BasicStroke(1));
            }
        }
    }

    // These methods return pixel coordinates of the top-left corner of a tile
    private int x(int col) { return MARGIN + col * (CELL + GAP); }
    private int y(int row) { return MARGIN + row * (CELL + GAP); }

    // These methods are for notifications receipt : we just repaint the board
    public void updateWallPlaced(Wall wall) { repaint(); }
    public void updatePawnMoved() { repaint(); }
    public void updateCurrentPawn() { repaint(); }
    public void updateStep(Step step) {}
}

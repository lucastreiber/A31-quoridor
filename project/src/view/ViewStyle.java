package view;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;

public final class ViewStyle {

    public static final Color DEFAULT_COLOR = new Color(40, 90, 200);
    public static final Dimension BUTTON_SIZE = new Dimension(250, 45);
    public static final Color SELECTED_COLOR = new Color(20, 160, 80);
    public static final Color[] CLASSIC_PAWN_COLORS = {Color.RED, Color.GREEN, Color.BLUE, Color.YELLOW};
    public static final Image PACMAN_IMAGE = loadImage("/images/pacman.png");
    public static final Image[] GHOST_PAWN_IMAGES = {loadImage("/images/red_ghost.png"), loadImage("/images/blue_ghost.png"), loadImage("/images/green_ghost.png"), loadImage("/images/pink_ghost.png")};
    private static int m_currentColorIndex = 0;
    private static int m_currentGhostIndex = 0;

    // This constructor is private : ViewStyle is a utility class, nobody needs to create a ViewStyle object
    private ViewStyle() { }

    // This method gives the same style to all the given buttons
    public static void customizeButtons(JButton[] myList) {

        for (JButton button : myList) {
            button.setFont(new Font("Arial", Font.BOLD, 18));
            button.setForeground(Color.WHITE);

            button.setBackground(DEFAULT_COLOR);
            button.setOpaque(true);
            button.setBorderPainted(false);
            button.setFocusPainted(false);
            button.setPreferredSize(BUTTON_SIZE);

            button.setBorder(BorderFactory.createEmptyBorder(10, 25, 10, 25));
            button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        }

    }

    // This method enables or disables a button, and greys it out when it is disabled
    public static void setButtonEnabled(JButton button, boolean enabled) {
        button.setEnabled(enabled);
        button.setBackground(enabled ? DEFAULT_COLOR : Color.GRAY);
    }

    // This method loads an image from the resources of the program, or returns null if it is not found
    private static Image loadImage(String path) {
        try {
            return ImageIO.read(ViewStyle.class.getResource(path));
        } catch (Exception e) {
            System.out.println("Image not found : " + path);
            return null;
        }
    }

    // This method gives the color of the next classic pawn : each pawn gets the next color of the list
    public static Color getNextClassicColor()  {
        Color ret = CLASSIC_PAWN_COLORS[m_currentColorIndex];
        int next = (m_currentColorIndex + 1) % CLASSIC_PAWN_COLORS.length;
        m_currentColorIndex = next;
        return ret;
    }

    // This method gives the image of the next ghost : each ghost gets the next image of the list
    public static Image getNextGhostIcon()  {
        Image ret = GHOST_PAWN_IMAGES[m_currentGhostIndex];
        int next = (m_currentGhostIndex + 1) % GHOST_PAWN_IMAGES.length;
        m_currentGhostIndex = next;
        return ret;
    }

    // This method is called before creating the pawn views : player 1 is always red, the first ghost always the same
    public static void resetPawnStyles() {
        m_currentColorIndex = 0;
        m_currentGhostIndex = 0;
    }
}

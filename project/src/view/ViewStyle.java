package view;

import javax.swing.*;
import java.awt.*;

public final class ViewStyle {

    public static final Color DEFAULT_COLOR = new Color(40, 90, 200);
    public static final Dimension BUTTON_SIZE = new Dimension(250, 45);
    public static final Color SELECTED_COLOR = new Color(20, 160, 80);
    public static final Color[] PAWN_COLORS = {Color.RED, Color.GREEN, Color.BLUE, Color.YELLOW};

    // This class is for utility only : nobody needs to create a ViewStyle object
    private ViewStyle() { }

    public static void customizeButtons(JButton[] myList) {

        for (JButton btn : myList) {
            btn.setFont(new Font("Arial", Font.BOLD, 18));
            btn.setForeground(Color.WHITE);

            btn.setBackground(DEFAULT_COLOR);
            btn.setOpaque(true);
            btn.setBorderPainted(false);
            btn.setFocusPainted(false);
            btn.setPreferredSize(BUTTON_SIZE);

            btn.setBorder(BorderFactory.createEmptyBorder(10, 25, 10, 25));
            btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        }

    }
}

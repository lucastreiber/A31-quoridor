package view;

import controller.Controller;
import model.*;

import javax.swing.*;

public class MainWindow extends JFrame implements GameObserver {
    private Game m_game;
    private ConfigScreen m_configScreen;
    private PlacementScreen m_placementScreen;
    private PlayingScreen m_playingScreen;
    private EndScreen m_endScreen;

    public MainWindow(Controller controller){
        super("Quoridor");
        m_configScreen = new ConfigScreen(controller);
        m_placementScreen = new PlacementScreen(controller);
        m_playingScreen = new PlayingScreen(controller);
        m_endScreen = new EndScreen(controller);
        showScreen(m_configScreen);
    }

    public void setGame(Game game) {
        m_game = game;
    }


    public void updateStep(Step step) {
        switch (step) {
            case PLACEMENT -> showScreen(m_placementScreen);
            case PLAYING -> {
                m_playingScreen.setGame(m_game);
                showScreen(m_playingScreen);
            }
            case END -> {
                //m_endScreen.setGame(m_app.getGame());
                showScreen(m_endScreen);
            }
        }
    }

    @Override
    public void updateCurrentPawn(){}

    private void showScreen(JPanel screen) {
        setContentPane(screen);
        pack();
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }

    public void showConfigScreen() {
        showScreen(m_configScreen);
    }
}

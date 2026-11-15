package view;

import controller.Controller;
import model.AppModel;
import model.AppObserver;
import model.Step;

import javax.swing.*;

public class MainWindow extends JFrame implements AppObserver {

    private AppModel m_app;
    private ConfigScreen m_configScreen;
    private PlacementScreen m_placementScreen;
    private PlayingScreen m_playingScreen;
    private EndScreen m_endScreen;

    public MainWindow(AppModel app, Controller controller){
        super("Quoridor");

        m_app = app;
        m_configScreen = new ConfigScreen(controller);
        m_placementScreen = new PlacementScreen(controller);
        m_playingScreen = new PlayingScreen(controller);
        m_endScreen = new EndScreen(controller);
    }

    public void updateStep(Step step) {
        switch (step) {
            case CONFIG -> showScreen(m_configScreen);
            case PLACEMENT -> showScreen(m_placementScreen);
            case PLAYING -> {
                m_playingScreen.setGame(m_app.getGame());
                showScreen(m_playingScreen);
            }
            case END -> {
                //m_endScreen.setGame(m_app.getGame());
                showScreen(m_endScreen);
            }
        }
    }

    private void showScreen(JPanel screen) {
        setContentPane(screen);
        pack();
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }
}

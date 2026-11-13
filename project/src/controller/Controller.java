package controller;

import model.*;

public class Controller implements GameObserver {

    private AppModel m_app;
    private Game m_game;

    public Controller(AppModel app) {
        m_app = app;
    }

    public void restart() {
        m_app.setStep(Step.CONFIG);
    }

    @Override
    public void updateGameOver() {
        m_app.setStep(Step.END);
    }
}

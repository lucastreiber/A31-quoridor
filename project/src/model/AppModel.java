package model;

import java.util.ArrayList;

public class AppModel {

    private ArrayList<AppObserver> m_observers;
    private Step m_currentStep;
    private Game m_game;

    public AppModel() {
        m_observers = new ArrayList<>();
        m_currentStep = Step.CONFIG;
    }

    public void addObserver(AppObserver e)
    {
        m_observers.add(e);
    }

    public void setStep(Step step)
    {
        m_currentStep = step;
        notifyObserversStep();
    }

    private void notifyObserversStep()
    {
        for ( AppObserver obs : m_observers ) {
            obs.updateStep(m_currentStep);
        }
    }

    public void setGame(Game game) {
        m_game = game;
    }

    public Game getGame() {
        return m_game;
    }
}

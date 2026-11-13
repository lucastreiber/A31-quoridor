package model;

import java.util.ArrayList;

public class AppModel {

    private ArrayList<AppObserver> m_observers;
    private Step m_currentStep;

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
}

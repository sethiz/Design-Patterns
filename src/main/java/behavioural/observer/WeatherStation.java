package behavioural.observer;

import java.util.ArrayList;
import java.util.List;

public class WeatherStation implements Subject {
    int temperature;
    private final List<Observer> observers = new ArrayList<>();

    public int getTemperature() {
        return temperature;
    }

    public void setTemperature(int temperature) {
        this.temperature = temperature;
        notifyObservers();
    }

    @Override
    public void addObserver(Observer observer) {
        observers.add(observer);
    }

    @Override
    public void removeObserver(Observer observer) {
        observers.remove(observer);
    }

    // push based observer
    @Override
    public void notifyObservers() {
        for (Observer observer : observers) {
            observer.updateTemperature(temperature);
        }
    }

    // pull based
    public void notifyObs() {
        for (Observer observer : observers) {
//          observer.update(); we don't send state, only update that change is there
        }
    }
}
package com.dalal;

import java.util.ArrayList;
import java.util.List;

public class ObservableImpl implements Observable {
    private String name;
    private List<Observer> observers = new ArrayList<>();

    public ObservableImpl(String name) {
        this.name = name;
    }

    public void setName(String name) {
        this.name = name;
        notifyObservers();
    }

    public String getName() {
        return name;
    }
    @Override
    public void addObserver(Observer observer) {
        observers.add(observer);
    }

    @Override
    public void removeObserver(Observer observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers() {
        for (Observer observer : observers) {
            observer.update(this);
        }
    }

    @Override
    public String getState() {
        return getName();
    }
}

package com.dalal;

public class ObserverImpl implements Observer {

    private String name;

    @Override
    public void update(Observable observable) {
            name = observable.getState();
    }

    public String getName() {
        return name;
    }
}

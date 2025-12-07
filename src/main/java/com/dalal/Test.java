package com.dalal;

public class Test {
    public static void main(String[] args) {
        ObserverImpl observer = new ObserverImpl();
        ObserverImpl observer1 = new ObserverImpl();
        ObserverImpl observer2 = new ObserverImpl();

        ObservableImpl observable = new ObservableImpl("youness");
        observable.addObserver(observer);
        observable.addObserver(observer1);
        observable.addObserver(observer2);

        observable.setName("dalal");

        System.out.println(observable.getState());
        System.out.println(observer.getName());
        System.out.println(observer1.getName());
        System.out.println(observer2.getName());
    }
}

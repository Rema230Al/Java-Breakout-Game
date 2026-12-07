package com.zetcode;

import java.util.ArrayList;
import java.util.List;

// OBSERVER: SUBJECT 
public class BrickSubject {

    private List<BrickObserver> observers = new ArrayList<BrickObserver>();

    // the state the observers care about
    private int bricksBroken;

    public int getBricksBroken() {
        return bricksBroken;
    }

    public void setBricksBroken(int bricksBroken) {
        this.bricksBroken = bricksBroken;
        notifyAllObservers();
    }

    public void attach(BrickObserver observer) {
        observers.add(observer);
    }

    public void notifyAllObservers() {
        for (BrickObserver observer : observers) {
            observer.update();
        }
    }
}

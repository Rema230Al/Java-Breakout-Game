package com.zetcode;

// OBSERVER: OBSERVER 
public abstract class BrickObserver {

    protected BrickSubject subject;

    public abstract void update();
}

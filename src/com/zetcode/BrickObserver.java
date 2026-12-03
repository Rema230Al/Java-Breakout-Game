package com.zetcode;

// OBSERVER: OBSERVER (slide 69: Observer)
public abstract class BrickObserver {

    protected BrickSubject subject;

    public abstract void update();
}

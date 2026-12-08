package com.zetcode;

// observer interface
public abstract class BrickObserver {

    protected BrickSubject subject;

    public abstract void update();
}

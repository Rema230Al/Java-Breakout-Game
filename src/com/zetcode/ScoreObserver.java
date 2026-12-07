package com.zetcode;

import javax.swing.JFrame;

// OBSERVER: CONCRETE OBSERVER 
// shows the score in the window title
public class ScoreObserver extends BrickObserver {

    private JFrame window;

    public ScoreObserver(BrickSubject subject, JFrame window) {
        this.subject = subject;
        this.subject.attach(this);
        this.window = window;
    }

    @Override
    public void update() {
        window.setTitle("Breakout - Score: " + subject.getBricksBroken() * 10);
    }
}

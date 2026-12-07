package com.zetcode;

import java.awt.Graphics2D;

// STATE: CONCRETE STATE 
public class PausedState implements GameState {

    // nothing moves while paused
    public void update(Board board) { }

    public void draw(Board board, Graphics2D g2d) {
        board.drawPaused(g2d);
    }

    // changes the context's state 
    public void pausePressed(Board board) {
        board.setState(new PlayingState());
    }
}

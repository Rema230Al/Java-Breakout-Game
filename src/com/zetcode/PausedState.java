package com.zetcode;

import java.awt.Graphics2D;

// STATE: CONCRETE STATE (slide 80: StopState)
public class PausedState implements GameState {

    // nothing moves while paused
    public void update(Board board) { }

    public void draw(Board board, Graphics2D g2d) {
        board.drawPaused(g2d);
    }

    // changes the context's state (slide 80: context.setState)
    public void pausePressed(Board board) {
        board.setState(new PlayingState());
    }
}

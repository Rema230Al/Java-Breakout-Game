package com.zetcode;

import java.awt.Graphics2D;

// STATE: CONCRETE STATE (slide 81: StartState)
public class PlayingState implements GameState {

    public void update(Board board) {
        board.updateGame();
    }

    public void draw(Board board, Graphics2D g2d) {
        board.drawObjects(g2d);
    }

    // changes the context's state (slide 81: context.setState)
    public void pausePressed(Board board) {
        board.setState(new PausedState());
    }
}

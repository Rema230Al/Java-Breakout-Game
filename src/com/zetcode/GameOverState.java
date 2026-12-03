package com.zetcode;

import java.awt.Graphics2D;

// STATE: CONCRETE STATE (slide 80: StopState)
public class GameOverState implements GameState {

    // "Game Over" or "Victory"
    private String message;

    public GameOverState(String message) {
        this.message = message;
    }

    // nothing moves after the game ends
    public void update(Board board) { }

    public void draw(Board board, Graphics2D g2d) {
        board.gameFinished(g2d, message);
    }

    // pausing a finished game does nothing
    public void pausePressed(Board board) { }
}

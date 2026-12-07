package com.zetcode;

import java.awt.Graphics2D;

// STATE: STATE INTERFACE 
// one method per thing that behaves differently in each state
public interface GameState {

    // every timer tick
    public void update(Board board);

    // every repaint
    public void draw(Board board, Graphics2D g2d);

    // the P key
    public void pausePressed(Board board);
}

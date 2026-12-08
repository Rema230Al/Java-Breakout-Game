package com.zetcode;

// builder interface
public interface LevelBuilder {


    void buildPaddle();

    void buildBall();

    void buildBricks();

    Level getLevel();
}

package com.zetcode;

public class LevelDirector {

    
    private final LevelBuilder builder;

    public LevelDirector(LevelBuilder builder) {
        this.builder = builder;
    }

  
    public void makeLevel() {
        builder.buildPaddle();
        builder.buildBall();
        builder.buildBricks();
    }


    public Level getLevel() {
        return builder.getLevel();
    }
}

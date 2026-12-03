package com.zetcode;

// OBSERVER: CONCRETE OBSERVER (slide 69: BinaryObserver)
// shows a message in the game
public class MessageObserver extends BrickObserver {

    private Board board;
    private int brickCount;

    public MessageObserver(BrickSubject subject, Board board, int brickCount) {
        this.subject = subject;
        this.subject.attach(this);
        this.board = board;
        this.brickCount = brickCount;
    }

    @Override
    public void update() {

        if (subject.getBricksBroken() == 5) {

            board.showMessage("Great job!");
        }

        if (subject.getBricksBroken() == brickCount / 2) {

            board.showMessage("Halfway there!");
        }
    }
}

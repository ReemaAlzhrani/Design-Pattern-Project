package com.zetcode.state;

import com.zetcode.GameController;

import java.awt.Graphics;
import java.awt.image.ImageObserver;

// State Pattern - ConcreteState
// The game has ended (won or lost): nothing moves any more and
// the final message is shown. Fire and pause do nothing.
public class GameOverState implements GameState {

    private final String message;

    public GameOverState(String message) {

        this.message = message;
    }

    @Override
    public void update(GameController controller) {

        // the game is over: nothing moves
    }

    @Override
    public void draw(GameController controller, Graphics g, ImageObserver observer) {

        controller.drawMessage(g, message);
    }

    @Override
    public void fire(GameController controller) {

        // the game is over
    }

    @Override
    public void togglePause(GameController controller) {

        // a finished game cannot be paused
    }
}

package com.zetcode.state;

import com.zetcode.GameController;

import java.awt.Graphics;
import java.awt.image.ImageObserver;

// State Pattern - ConcreteState
// اللعبه خلصت (فاز او خسر)، نعرض الرساله بس وما يشتغل اي زر
public class GameOverState implements GameState {

    private final String message;

    public GameOverState(String message) {

        this.message = message;
    }

    @Override
    public void update(GameController controller) {

        // اللعبه خلصت محد يتحرك
    }

    @Override
    public void draw(GameController controller, Graphics g, ImageObserver observer) {

        controller.drawMessage(g, message);
    }

    @Override
    public void fire(GameController controller) {

        // اللعبه خلصت
    }

    @Override
    public void togglePause(GameController controller) {

        // ما ينفع نسوي بوز بعد ما خلصت
    }
}

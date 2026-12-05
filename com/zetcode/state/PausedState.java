package com.zetcode.state;

import com.zetcode.Commons;
import com.zetcode.GameController;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.image.ImageObserver;

// State Pattern - ConcreteState
// اللعبه واقفه، محد يتحرك وما يقدر يطلق، ولو ضغط P يرجع PlayingState
public class PausedState implements GameState {

    @Override
    public void update(GameController controller) {

        // وقت البوز محد يتحرك
    }

    @Override
    public void draw(GameController controller, Graphics g, ImageObserver observer) {

        g.setColor(Color.green);
        g.drawLine(0, Commons.GROUND, Commons.BOARD_WIDTH, Commons.GROUND);

        controller.getGame().draw(g, observer);
        controller.drawMessage(g, "Paused - press P to continue");
    }

    @Override
    public void fire(GameController controller) {

        // ما يقدر يطلق وهو بوز
    }

    @Override
    public void togglePause(GameController controller) {

        controller.setState(new PlayingState());
    }
}

package com.zetcode.state;

import com.zetcode.Commons;
import com.zetcode.GameController;
import com.zetcode.GameFacade;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.image.ImageObserver;

// State Pattern - ConcreteState
// اللعبه شغاله وكل شي يتحرك، ولما تخلص نروح GameOverState
public class PlayingState implements GameState {

    @Override
    public void update(GameController controller) {

        GameFacade game = controller.getGame();

        game.update();

        if (game.isGameOver()) {
            controller.setState(new GameOverState(game.getMessage()));
        }
    }

    @Override
    public void draw(GameController controller, Graphics g, ImageObserver observer) {

        g.setColor(Color.green);
        g.drawLine(0, Commons.GROUND, Commons.BOARD_WIDTH, Commons.GROUND);

        controller.getGame().draw(g, observer);
    }

    @Override
    public void fire(GameController controller) {

        controller.getGame().fire();
    }

    @Override
    public void togglePause(GameController controller) {

        controller.setState(new PausedState());
    }
}

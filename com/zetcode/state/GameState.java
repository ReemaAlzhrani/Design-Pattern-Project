package com.zetcode.state;

import com.zetcode.GameController;

import java.awt.Graphics;
import java.awt.image.ImageObserver;

// State Pattern - State
// GameController (the context) keeps one GameState and passes every request to it.
// Each state class decides what that request means in its own situation.
public interface GameState {

    void update(GameController controller);

    void draw(GameController controller, Graphics g, ImageObserver observer);

    void fire(GameController controller);

    void togglePause(GameController controller);
}

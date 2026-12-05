package com.zetcode.state;

import com.zetcode.GameController;

import java.awt.Graphics;
import java.awt.image.ImageObserver;

// State Pattern - State
// الجيم كنترولر يحفظ ستيت وحده ويعطيها الطلبات، وكل ستيت تتصرف بطريقتها
public interface GameState {

    void update(GameController controller);

    void draw(GameController controller, Graphics g, ImageObserver observer);

    void fire(GameController controller);

    void togglePause(GameController controller);
}

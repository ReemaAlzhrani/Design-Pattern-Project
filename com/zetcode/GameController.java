package com.zetcode;

import com.zetcode.state.GameState;
import com.zetcode.state.PlayingState;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.image.ImageObserver;

// State Pattern - Context, and Command Pattern - Receiver.
// Board holds only this object (like it holds only GameFacade in Stage 2).
// It keeps the current GameState and passes every request to it.
// The commands call its methods when a key is pressed or released.
public class GameController {

    private final GameFacade game = new GameFacade(); // Facade (Stage 2)
    private GameState state;

    public GameController() {

        game.newGame();
        state = new PlayingState();
    }

    // ---------------------------------------------------------------
    // Called by Board on every timer tick and repaint
    // ---------------------------------------------------------------

    public void update() {

        state.update(this);
    }

    public void draw(Graphics g, ImageObserver observer) {

        state.draw(this, g, observer);
    }

    // ---------------------------------------------------------------
    // Receiver: actions called by the commands
    // ---------------------------------------------------------------

    public void moveLeft() {

        game.movePlayerLeft();
    }

    public void moveRight() {

        game.movePlayerRight();
    }

    public void stopMoving() {

        game.stopPlayer();
    }

    public void fire() {

        state.fire(this);          // the state decides if firing is allowed
    }

    public void togglePause() {

        state.togglePause(this);   // the state decides what P means
    }

    // ---------------------------------------------------------------
    // Context: used by the state classes
    // ---------------------------------------------------------------

    public void setState(GameState state) {

        this.state = state;
    }

    public GameFacade getGame() {

        return game;
    }

    // Draws a message box in the middle of the board
    public void drawMessage(Graphics g, String message) {

        g.setColor(new Color(0, 32, 48));
        g.fillRect(50, Commons.BOARD_WIDTH / 2 - 30, Commons.BOARD_WIDTH - 100, 50);
        g.setColor(Color.white);
        g.drawRect(50, Commons.BOARD_WIDTH / 2 - 30, Commons.BOARD_WIDTH - 100, 50);

        var small = new Font("Helvetica", Font.BOLD, 14);
        var fontMetrics = g.getFontMetrics(small);

        g.setFont(small);
        g.drawString(message, (Commons.BOARD_WIDTH - fontMetrics.stringWidth(message)) / 2,
                Commons.BOARD_WIDTH / 2);
    }
}

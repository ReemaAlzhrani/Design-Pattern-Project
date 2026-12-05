package com.zetcode;

import com.zetcode.state.GameState;
import com.zetcode.state.PlayingState;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.image.ImageObserver;

// State Pattern - Context + Command Pattern - Receiver
// البورد ماعنده الا هذا الاوبجكت (زي ما كان عنده الفاساد بس في ستيج 2)
// يحفظ الستيت الحاليه ويعطيها كل طلب
public class GameController {

    private final GameFacade game = new GameFacade(); // الفاساد من ستيج 2
    private GameState state;

    public GameController() {

        game.newGame();
        state = new PlayingState();
    }

    // البورد يناديها كل تك وكل رسم

    public void update() {

        state.update(this);
    }

    public void draw(Graphics g, ImageObserver observer) {

        state.draw(this, g, observer);
    }

    // Receiver: الكوماندز تنادي هذي الميثودز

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

        state.fire(this);          // الستيت تقرر يقدر يطلق ولا لا
    }

    public void togglePause() {

        state.togglePause(this);   // الستيت تقرر وش يسوي زر P
    }

    // Context: الستيتس تستخدمها

    public void setState(GameState state) {

        this.state = state;
    }

    public GameFacade getGame() {

        return game;
    }

    // يرسم الرساله في نص الشاشه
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

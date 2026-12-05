package com.zetcode;

import com.zetcode.sprite.Alien;
import com.zetcode.sprite.AlienGroup;

import java.awt.Graphics;
import java.awt.image.ImageObserver;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

// Facade Pattern - Subsystem
// كلاس الالينز (24 الين) والقنابل حقتهم، الفاساد هو اللي يكلمه
public class AlienFleet {

    private final List<Alien> aliens = new ArrayList<>();
    private final AlienGroup fleet = new AlienGroup();
    private final Random generator = new Random();

    private int direction = -1;

    public AlienFleet() {

        // Prototype: نسوي الين واحد والباقي ننسخهم منه
        Alien prototype = new Alien(Commons.ALIEN_INIT_X, Commons.ALIEN_INIT_Y);

        for (int i = 0; i < 4; i++) {

            // Composite: كل صف قروب جوا الفليت
            AlienGroup row = new AlienGroup();
            fleet.add(row);

            for (int j = 0; j < 6; j++) {

                int x = Commons.ALIEN_INIT_X + 18 * j;
                int y = Commons.ALIEN_INIT_Y + 18 * i;

                Alien alien = prototype.clone();
                alien.setX(x);
                alien.setY(y);
                alien.getBomb().setX(x);
                alien.getBomb().setY(y);

                aliens.add(alien);
                row.add(alien);
            }
        }
    }

    public List<Alien> getAliens() {

        return aliens;
    }

    // لو وصلو الطرف ينزلون تحت وبعدين يتحركون يمين ويسار
    public void move() {

        for (Alien alien : aliens) {

            if (!alien.isVisible()) {
                continue;
            }

            int x = alien.getX();

            if (x >= Commons.BOARD_WIDTH - Commons.BORDER_RIGHT && direction != -1) {
                direction = -1;
                fleet.moveDown(Commons.GO_DOWN);
            }

            if (x <= Commons.BORDER_LEFT && direction != 1) {
                direction = 1;
                fleet.moveDown(Commons.GO_DOWN);
            }
        }

        // Composite - نحرك كل الالينز مره وحده
        fleet.move(direction);
    }

    // ترجع ترو لو فيه الين وصل الارض
    public boolean hasLanded() {

        for (Alien alien : aliens) {

            if (alien.isVisible() && alien.getY() > Commons.GROUND - Commons.ALIEN_HEIGHT) {
                return true;
            }
        }

        return false;
    }

    // ينزل قنابل عشوائي ويحرك اللي نازله
    public void updateBombs() {

        for (Alien alien : aliens) {

            Alien.Bomb bomb = alien.getBomb();

            if (generator.nextInt(15) == Commons.CHANCE && alien.isVisible() && bomb.isDestroyed()) {
                bomb.setDestroyed(false);
                bomb.setX(alien.getX());
                bomb.setY(alien.getY());
            }

            if (!bomb.isDestroyed()) {

                bomb.setY(bomb.getY() + 1);

                if (bomb.getY() >= Commons.GROUND - Commons.BOMB_HEIGHT) {
                    bomb.setDestroyed(true);
                }
            }
        }
    }

    public void draw(Graphics g, ImageObserver observer) {

        fleet.draw(g, observer);

        for (Alien alien : aliens) {

            Alien.Bomb bomb = alien.getBomb();

            if (!bomb.isDestroyed()) {
                g.drawImage(bomb.getImage(), bomb.getX(), bomb.getY(), observer);
            }
        }
    }
}

package com.zetcode;

import com.zetcode.sprite.Alien;
import com.zetcode.sprite.Player;
import com.zetcode.sprite.Shot;

import java.util.List;

// Facade Pattern - Subsystem
// بس يشيك اذا صار تصادم، ما يغير شي. الفاساد هو اللي يقرر وش يصير بعدها
public class CollisionDetector {

    // يرجع الالين اللي انضرب، ولو ما انضرب احد يرجع null
    public Alien findAlienHitByShot(Shot shot, List<Alien> aliens) {

        if (!shot.isVisible()) {
            return null;
        }

        for (Alien alien : aliens) {

            if (alien.isVisible()
                    && shot.getX() >= alien.getX()
                    && shot.getX() <= alien.getX() + Commons.ALIEN_WIDTH
                    && shot.getY() >= alien.getY()
                    && shot.getY() <= alien.getY() + Commons.ALIEN_HEIGHT) {

                return alien;
            }
        }

        return null;
    }

    // يرجع القنبله اللي جت في اللاعب، او null
    public Alien.Bomb findBombHittingPlayer(Player player, List<Alien> aliens) {

        if (!player.isVisible()) {
            return null;
        }

        for (Alien alien : aliens) {

            Alien.Bomb bomb = alien.getBomb();

            if (!bomb.isDestroyed()
                    && bomb.getX() >= player.getX()
                    && bomb.getX() <= player.getX() + Commons.PLAYER_WIDTH
                    && bomb.getY() >= player.getY()
                    && bomb.getY() <= player.getY() + Commons.PLAYER_HEIGHT) {

                return bomb;
            }
        }

        return null;
    }
}

package com.zetcode;

import com.zetcode.sprite.Alien;
import com.zetcode.sprite.Player;
import com.zetcode.sprite.Shot;

import java.util.List;

// Part of the game subsystem behind GameFacade:
// only answers "did something hit something?".
// It changes nothing; GameFacade decides what happens after a hit.
public class CollisionDetector {

    // Returns the alien hit by the shot, or null if nothing was hit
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

    // Returns the bomb that hit the player, or null if none did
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

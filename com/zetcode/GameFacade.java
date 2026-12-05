package com.zetcode;

import com.zetcode.sprite.Alien;
import com.zetcode.sprite.Player;
import com.zetcode.sprite.Shot;

import javax.swing.ImageIcon;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.image.ImageObserver;

// Facade Pattern - Facade
// The client talks only to this class. Behind it is the game subsystem:
// AlienFleet, CollisionDetector, SoundManager, Player and Shot.
// Each public method is one simple request; the facade passes the work
// to the subsystem classes and only decides what happens next.
public class GameFacade {

    private static final String WIN_MESSAGE = "Game won!";

    // Subsystem
    private final SoundManager sound = new SoundManager();
    private final CollisionDetector collisions = new CollisionDetector();
    private AlienFleet fleet;
    private Player player;
    private Shot shot;

    private final Image explosion = new ImageIcon("images/explosion.png").getImage();

    private int deaths;
    private boolean gameOver;
    private String message;

    // ---------------------------------------------------------------
    // Requests from the client
    // ---------------------------------------------------------------

    // Creates the player, the shot and the 24 aliens
    public void newGame() {

        fleet = new AlienFleet();
        player = new Player();
        shot = new Shot();

        deaths = 0;
        gameOver = false;
        message = "";
    }

    // One step of the game. It also decides if the game has ended
    // and plays the right sound, so the client never needs the rules.
    public void update() {

        if (gameOver) {
            return;
        }

        if (player.isDying()) {
            player.die();
            endGame("Game Over");
            return;
        }

        if (deaths == Commons.NUMBER_OF_ALIENS_TO_DESTROY) {
            endGame(WIN_MESSAGE);
            return;
        }

        player.act();
        updateShot();

        fleet.move();

        if (fleet.hasLanded()) {
            endGame("Invasion!");
            return;
        }

        fleet.updateBombs();

        Alien.Bomb bomb = collisions.findBombHittingPlayer(player, fleet.getAliens());

        if (bomb != null) {
            bomb.setDestroyed(true);
            player.setImage(explosion);
            player.setDying(true);
        }
    }

    public void draw(Graphics g, ImageObserver observer) {

        fleet.draw(g, observer);

        if (player.isVisible()) {
            g.drawImage(player.getImage(), player.getX(), player.getY(), observer);
        }

        if (shot.isVisible()) {
            g.drawImage(shot.getImage(), shot.getX(), shot.getY(), observer);
        }
    }

    public void movePlayerLeft() {

        player.moveLeft();
    }

    public void movePlayerRight() {

        player.moveRight();
    }

    public void stopPlayer() {

        player.stop();
    }

    // The player fires: a new shot and its sound
    public void fire() {

        if (!gameOver && !shot.isVisible()) {
            shot = new Shot(player.getX(), player.getY());
            sound.playShot(); // صوت النار
        }
    }

    public boolean isGameOver() {

        return gameOver;
    }

    // "Game won!", "Game Over" or "Invasion!"
    public String getMessage() {

        return message;
    }

    // ---------------------------------------------------------------
    // Hidden work inside the facade
    // ---------------------------------------------------------------

    private void updateShot() {

        if (!shot.isVisible()) {
            return;
        }

        Alien hit = collisions.findAlienHitByShot(shot, fleet.getAliens());

        if (hit != null) {
            hit.setImage(explosion);
            hit.setDying(true);
            deaths++;
            sound.playExplosion(); // صوت الانفجار لما يصيب الالين
            shot.die();
            return;
        }

        int y = shot.getY() - 4;

        if (y < 0) {
            shot.die();
        } else {
            shot.setY(y);
        }
    }

    private void endGame(String endMessage) {

        gameOver = true;
        message = endMessage;

        if (WIN_MESSAGE.equals(endMessage)) {
            sound.playWin();       // صوت الفوز
        } else {
            sound.playGameOver();  // صوت الخساره
        }
    }
}

package com.zetcode;

import com.zetcode.sprite.Alien;
import com.zetcode.sprite.Player;
import com.zetcode.sprite.Shot;

import javax.swing.ImageIcon;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.image.ImageObserver;

// Facade Pattern - Facade
// الكلاينت يكلم هذا الكلاس بس، وهو يوزع الشغل على السب سستم
// (AlienFleet, CollisionDetector, SoundManager, Player, Shot)
public class GameFacade {

    private static final String WIN_MESSAGE = "Game won!";

    // السب سستم
    private final SoundManager sound = new SoundManager();
    private final CollisionDetector collisions = new CollisionDetector();
    private AlienFleet fleet;
    private Player player;
    private Shot shot;

    private final Image explosion = new ImageIcon("images/explosion.png").getImage();

    private int deaths;
    private boolean gameOver;
    private String message;

    // الميثودز اللي الكلاينت يستخدمها

    // يسوي اللاعب والطلقه والالينز
    public void newGame() {

        fleet = new AlienFleet();
        player = new Player();
        shot = new Shot();

        deaths = 0;
        gameOver = false;
        message = "";
    }

    // خطوه وحده من اللعبه + يشيك اذا خلصت اللعبه ويشغل الصوت المناسب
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

    // اللاعب يطلق: طلقه جديده وصوتها
    public void fire() {

        if (!gameOver && !shot.isVisible()) {
            shot = new Shot(player.getX(), player.getY());
            sound.playShot(); // صوت النار
        }
    }

    public boolean isGameOver() {

        return gameOver;
    }

    // رساله النهايه (فوز او خساره)
    public String getMessage() {

        return message;
    }

    // شغل داخلي محد يشوفه من برا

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

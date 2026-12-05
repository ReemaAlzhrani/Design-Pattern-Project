package com.zetcode;

import com.zetcode.command.FireCommand;
import com.zetcode.command.InputHandler;
import com.zetcode.command.MoveLeftCommand;
import com.zetcode.command.MoveRightCommand;
import com.zetcode.command.PauseCommand;
import com.zetcode.command.StopCommand;

import javax.swing.JPanel;
import javax.swing.Timer;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;

// Singleton (Stage 1) and Command client (Stage 3).
// Board only does the Swing work: the window, the timer and the key bindings.
// Every game request goes to GameController.
public class Board extends JPanel {

    private static Board instance; //برايفت عشان محد يوصل له من برا الكلاس وستاتيك عشان المتغيرات االكل يسوفها
// انستانت عشن نحفظ نسخه وحده

    private final GameController controller = new GameController();
    private Timer timer;

    private Board() { // عشان محد يوصل له من برا

        initBoard();
    }

    public static synchronized Board getInstance() {
// ساينكرونايزد عشان مايكرر الاوبجكت مرتين
        if (instance == null) {
            instance = new Board();
        }

        return instance;
    }

    private void initBoard() {

        addKeyListener(createInputHandler());
        setFocusable(true);
        setBackground(Color.black);

        timer = new Timer(Commons.DELAY, new GameCycle());
        timer.start();
    }

    // Command: Board is the client that links each key to its command
    private InputHandler createInputHandler() {

        InputHandler input = new InputHandler();

        input.bindPress(KeyEvent.VK_LEFT, new MoveLeftCommand(controller));
        input.bindPress(KeyEvent.VK_RIGHT, new MoveRightCommand(controller));
        input.bindPress(KeyEvent.VK_SPACE, new FireCommand(controller));
        input.bindPress(KeyEvent.VK_P, new PauseCommand(controller));

        input.bindRelease(KeyEvent.VK_LEFT, new StopCommand(controller));
        input.bindRelease(KeyEvent.VK_RIGHT, new StopCommand(controller));

        return input;
    }

    @Override
    public void paintComponent(Graphics g) {

        super.paintComponent(g);

        controller.draw(g, this);

        Toolkit.getDefaultToolkit().sync();
    }

    private class GameCycle implements ActionListener {

        @Override
        public void actionPerformed(ActionEvent e) {

            controller.update();
            repaint();
        }
    }
}

package com.zetcode.command;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.HashMap;
import java.util.Map;

// Command Pattern - Invoker
// Keeps a map from each key to its command. When a key is pressed or
// released it looks up the command and calls execute(), without knowing
// what the command does.
public class InputHandler extends KeyAdapter {

    private final Map<Integer, Command> pressCommands = new HashMap<>();
    private final Map<Integer, Command> releaseCommands = new HashMap<>();

    public void bindPress(int keyCode, Command command) {

        pressCommands.put(keyCode, command);
    }

    public void bindRelease(int keyCode, Command command) {

        releaseCommands.put(keyCode, command);
    }

    @Override
    public void keyPressed(KeyEvent e) {

        Command command = pressCommands.get(e.getKeyCode());

        if (command != null) {
            command.execute();
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {

        Command command = releaseCommands.get(e.getKeyCode());

        if (command != null) {
            command.execute();
        }
    }
}

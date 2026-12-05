package com.zetcode.command;

import com.zetcode.GameController;

// Command Pattern - ConcreteCommand
// Pauses the game or continues it.
public class PauseCommand implements Command {

    private final GameController controller;   // the receiver

    public PauseCommand(GameController controller) {

        this.controller = controller;
    }

    @Override
    public void execute() {

        controller.togglePause();
    }
}

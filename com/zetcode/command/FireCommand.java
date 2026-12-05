package com.zetcode.command;

import com.zetcode.GameController;

// Command Pattern - ConcreteCommand
// Fires a shot (only if the current game state allows it).
public class FireCommand implements Command {

    private final GameController controller;   // the receiver

    public FireCommand(GameController controller) {

        this.controller = controller;
    }

    @Override
    public void execute() {

        controller.fire();
    }
}

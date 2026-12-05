package com.zetcode.command;

import com.zetcode.GameController;

// Command Pattern - ConcreteCommand
// Stops the player when the arrow key is released.
public class StopCommand implements Command {

    private final GameController controller;   // the receiver

    public StopCommand(GameController controller) {

        this.controller = controller;
    }

    @Override
    public void execute() {

        controller.stopMoving();
    }
}

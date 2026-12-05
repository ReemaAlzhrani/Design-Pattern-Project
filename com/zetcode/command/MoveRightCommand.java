package com.zetcode.command;

import com.zetcode.GameController;

// Command Pattern - ConcreteCommand
// Moves the player to the right.
public class MoveRightCommand implements Command {

    private final GameController controller;   // the receiver

    public MoveRightCommand(GameController controller) {

        this.controller = controller;
    }

    @Override
    public void execute() {

        controller.moveRight();
    }
}

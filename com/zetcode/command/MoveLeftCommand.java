package com.zetcode.command;

import com.zetcode.GameController;

// Command Pattern - ConcreteCommand
// Moves the player to the left.
public class MoveLeftCommand implements Command {

    private final GameController controller;   // the receiver

    public MoveLeftCommand(GameController controller) {

        this.controller = controller;
    }

    @Override
    public void execute() {

        controller.moveLeft();
    }
}

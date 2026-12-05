package com.zetcode.command;

import com.zetcode.GameController;

// Command Pattern - ConcreteCommand
// يحرك اللاعب يسار
public class MoveLeftCommand implements Command {

    private final GameController controller;   // الريسيفر

    public MoveLeftCommand(GameController controller) {

        this.controller = controller;
    }

    @Override
    public void execute() {

        controller.moveLeft();
    }
}

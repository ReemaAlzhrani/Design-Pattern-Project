package com.zetcode.command;

import com.zetcode.GameController;

// Command Pattern - ConcreteCommand
// يحرك اللاعب يمين
public class MoveRightCommand implements Command {

    private final GameController controller;   // الريسيفر

    public MoveRightCommand(GameController controller) {

        this.controller = controller;
    }

    @Override
    public void execute() {

        controller.moveRight();
    }
}

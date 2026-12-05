package com.zetcode.command;

import com.zetcode.GameController;

// Command Pattern - ConcreteCommand
// يوقف اللعبه او يكملها
public class PauseCommand implements Command {

    private final GameController controller;   // الريسيفر

    public PauseCommand(GameController controller) {

        this.controller = controller;
    }

    @Override
    public void execute() {

        controller.togglePause();
    }
}

package com.zetcode.command;

import com.zetcode.GameController;

// Command Pattern - ConcreteCommand
// يطلق طلقه (لو الستيت تسمح)
public class FireCommand implements Command {

    private final GameController controller;   // الريسيفر

    public FireCommand(GameController controller) {

        this.controller = controller;
    }

    @Override
    public void execute() {

        controller.fire();
    }
}

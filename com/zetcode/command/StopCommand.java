package com.zetcode.command;

import com.zetcode.GameController;

// Command Pattern - ConcreteCommand
// يوقف اللاعب لما نشيل ايدنا عن الاسهم
public class StopCommand implements Command {

    private final GameController controller;   // الريسيفر

    public StopCommand(GameController controller) {

        this.controller = controller;
    }

    @Override
    public void execute() {

        controller.stopMoving();
    }
}

package com.zetcode.command;

// Command Pattern - Command
// Every player action is wrapped in an object with one method: execute().
public interface Command {

    void execute();
}

package com.scaler.splitwise.commands;

public interface Command {
    public boolean matches(String input);
    public void execute(String input);
    // The above methods take the input as the string means whatever the command/whatever the input is by the user
}

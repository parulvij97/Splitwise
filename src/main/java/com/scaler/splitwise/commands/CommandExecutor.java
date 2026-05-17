package com.scaler.splitwise.commands;

import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class CommandExecutor {
    // we make these 2 methods addCommand and removeCommand here because so that at the runtime if someone adds or remove command
    List<Command> commands=new ArrayList<>();
    public void addCommand(Command command){
        commands.add(command);
    }
    public void removeCommand(Command command){
        commands.remove(command);
    }
    public void execute(String input){
        for(Command command:commands){
            if(command.matches(input)){
                command.execute(input);
                return;//stop after it matches
            }
        }
    }
}
// we can have instead of these 2 methods that are - add and remove we can have only one method that is exceute
// and after public class CommandExecutor {
// List<Command> commands;
// public CommandExecutor(List<Command> commands){
// this.commands=commands; }


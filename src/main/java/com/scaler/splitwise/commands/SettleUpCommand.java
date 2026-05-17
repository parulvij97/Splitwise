package com.scaler.splitwise.commands;

import com.scaler.splitwise.controllers.SettleUpController;
import com.scaler.splitwise.dtos.SettleUpRequestDto;
import com.scaler.splitwise.dtos.SettleUpResponseDto;

import java.util.List;

public class SettleUpCommand implements Command {
    private SettleUpController controller;
    public SettleUpCommand(SettleUpController controller) {
        this.controller = controller;
    }
    @Override
    public boolean matches(String input) {
        // so we are building for this command u1 settleup that is command name and userid so we should have 2 tokens
        // firstly we will fetch the tokens so we break the given input string we can use split command in java for this
        // split helps me break the string into words
        List<String> tokens=List.of(input.split(" "));// assuming here that there will be only 1 space between the 2 words
        // and this will return the array we convert it

        return tokens.size()==2 && tokens.get(1).equalsIgnoreCase(CommandKeyword.SETTLE_UP);
    }
    // matches is responsible for 2 things that is-
    // firstly, it will see from the given input the keyword it matches or not
    // secondly, the input/tokens for this command is enough or not

    @Override
    public void execute(String input) {
        List<String> tokens=List.of(input.split(""));
        Long userId=Long.valueOf(tokens.get(0));// now we extracted the userId its responsibility is to call the correct controller now
        SettleUpRequestDto dtos=new SettleUpRequestDto();
        dtos.setUserId(userId);
        SettleUpResponseDto dto=controller.settleUpUser(dtos);
        // now we can print whatever we need to print
        System.out.println(dto);
    }
}

package store.controller;

import camp.nextstep.edu.missionutils.Console;
import store.exception.Validator;

import java.util.List;
import java.util.NoSuchElementException;

public class InputView {

    public String readMessage() {
        System.out.println("");
        String input = readInput(List.of(
                Validator::validateNotBlank
        ));
        return input;
    }

    private String readInput(List<Validator> validators) {
        try{
            String input = Console.readLine().trim();
            for (Validator v : validators) {
                v.validate(input);
            }
            return input;
        } catch(NoSuchElementException e){
            throw new IllegalArgumentException("입력이 비어있습니다.");
        }

    }
}
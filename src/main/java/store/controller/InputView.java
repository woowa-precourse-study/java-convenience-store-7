package store.controller;

import camp.nextstep.edu.missionutils.Console;
import store.exception.Validator;
import store.utils.Parser;

import java.util.List;
import java.util.NoSuchElementException;

public class InputView {

    public List<String> readPurchase() {
        System.out.println("구매하실 상품명과 수량을 입력해 주세요.");
        String input = readInput(List.of(
                Validator::validateNotBlank
        ));
        ;
        return Parser.splitBy(input,",");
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
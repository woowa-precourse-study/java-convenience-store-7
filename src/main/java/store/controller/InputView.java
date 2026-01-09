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

        return Parser.splitBy(input,",");
    }

    public String readPromotion(String name) {
        System.out.println("현재 %s은(는) 1개를 무료로 더 받을 수 있습니다. 추가하시겠습니까?");
        String input = readInput(List.of(
                Validator::validateNotBlank,
                Validator::validateChoice
        ));
        return input;
    }

    public String readMemberShip() {
        System.out.println("맴버십 할인을 받으시겠습니까? (Y/N)");
        String input = readInput(List.of(
                Validator::validateNotBlank,
                Validator::validateChoice
        ));
        return input;
    }

    public String readAdditionalPurchase() {
        System.out.println("감사합니다. 구매하고 싶은 다른 상품이 있나요? (Y/N");
        String input = readInput(List.of(
                Validator::validateNotBlank,
                Validator::validateChoice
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
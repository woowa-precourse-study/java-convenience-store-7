package store.controller;

import camp.nextstep.edu.missionutils.Console;
import store.domain.Product;
import store.domain.Promotion;
import store.exception.Validator;
import store.utils.Parser;

import java.util.List;
import java.util.NoSuchElementException;

public class InputView {

    public List<String> readProduct() {
        System.out.println("구매하실 상품명과 수량을 입력해 주세요. (예: [사이다-2],[감자칩-1])");
        String input = readInput(List.of(
                Validator::validateNotBlank
        ));
        List<String> ip=Parser.splitBy(input,",");
        return ip;
    }

    public boolean readPromotion(Product product){
        System.out.printf("현재 %s은(는) %d개를 무료로 더 받을 수 있습니다. 추가하시겠습니까? (Y/N)\n",product.getName(),product.getBuy());
        String input = readInput(List.of(
                Validator::validateNotBlank,
                Validator::validateChoice
        ));
        if (input.equals("Y")){
            return true;
        }
        return false;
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
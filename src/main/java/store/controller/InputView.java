package store.controller;

import camp.nextstep.edu.missionutils.Console;
import store.domain.vo.Product;
import java.text.DecimalFormat;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class InputView {
    private static final String WELCOME_MESSAGE = "안녕하세요. W편의점입니다.\n현재 보유하고 있는 상품입니다.\n";
    private static final String REQUEST_PURCHASE = "구매하실 상품명과 수량을 입력해주세요. (예: [사이다-2],[감자칩-1])";
    private static final String REQUEST_MEMBERSHIP = "맴버십 할인을 받으시겠습니까? (Y/N)";
    private static final String REQUEST_ADDITIONAL_PURCHASE = "감사합니다. 구매하고 싶은 다른 상품이 있나요? (Y/N)";


    void printCurrentItems(Map<String, Product> products){
        System.out.println(WELCOME_MESSAGE);
        printProduct(products);
    }

    List<String> readPurchase(Map<String, Product> products){
        System.out.println(REQUEST_PURCHASE);
        List<String> productAndAmount=List.of(Console.readLine().split(","));
        checkPurchaseInput(productAndAmount);
        return productAndAmount;
    }

    private void checkPurchaseInput(List<String> productAndAmount){
        Pattern pattern=Pattern.compile("^\\[[\s+]-[0-9+]\\]");
        for (String order:productAndAmount){
            Matcher matcher=pattern.matcher(order);
            if (!matcher.find()){
                throw new IllegalArgumentException("[ERROR] 올바르지 않은 형식으로 입력했습니다. 다시 입력해주세요.");
            }
        }
    }

    private void printProduct(Map<String, Product> products){
        // 편의점 출력
        DecimalFormat formatter = new DecimalFormat("#,##0");
        for (String productName:products.keySet()){
            String inventoryCount="재고 없음";
            if (!String.valueOf(products.get(productName).getPromotion()).equals("null")){
                List<String> product=products.get(productName).getInfo(true);
                if (!product.get(2).equals("0")){
                    inventoryCount=product.get(2)+"개";
                }
                System.out.println(String.format("- %s %s원 %s %s",product.get(0), formatter.format(Integer.parseInt(product.get(1))),inventoryCount,product.get(3)));
            }

            inventoryCount="재고 없음";
            List<String> product=products.get(productName).getInfo(false);
            if (!product.get(2).equals("0")){
                inventoryCount=product.get(2)+"개";
            }
            System.out.println(String.format("- %s %s원 %s",product.get(0), formatter.format(Integer.parseInt(product.get(1))),inventoryCount));

        }
    }


}


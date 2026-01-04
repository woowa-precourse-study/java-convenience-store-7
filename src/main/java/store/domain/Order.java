package store.domain;

import store.domain.vo.Product;

public class Order {
    private final String productName;
    private final int amount;

    private Order(String productName, int amount){
        this.productName=productName;
        this.amount=amount;
    }

    public static Order buyOrder(String productName, int amount){
        validateProduct(productName);

        return new Order(productName,amount);
    }

//    INVALID_PRODUCT("존재하지 않는 상품입니다. 다시 입력해주세요."),
//    AMOUNT_LIMIT_EXCEEDED("재고 수량을 초과하여 구매할 수 없습니다. 다시 입력해주세요."),
//    INVALID_INPUT_ETC("잘못된 입력입니다. 다시 입력해주세요."),

    // 상품 확인
    private static void validateProduct(String name){

        throw new IllegalArgumentException("[ERROR] 존재하지 않는 상품입니다. 다시 입력해주세요.");
    }

    // 재고 확인
    private static void checkInventory(){

        throw new IllegalArgumentException("재고 수량을 초과하여 구매할 수 없습니다. 다시 입력해주세요.");
    }

    // 프로모션 확인
    public void applyPromotion(){

    }




}

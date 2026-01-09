package store.domain;

import camp.nextstep.edu.missionutils.DateTimes;

import java.util.Objects;

public class Product {
    private final String name;
    private final int price;
    private final Inventory inventory;
    private final Promotion promotion = null;

    public Product(String name, int price, Inventory inventory) {
        this.name = name;
        this.price = price;
        this.inventory = inventory;
    }


    public void validatePurchaseAvailable(int amount){
        if (inventory.getTotalInventory()<amount){
            throw new IllegalArgumentException("[ERROR] 재고 수량을 초과하여 구매할 수 없습니다. 다시 입력해주세요.");
        }
    }

    public void decreaseInventory(int amount){
        if (promotion!=null && promotion.isPromotionAvailable()){
            inventory.decreasePromotionInventoryFirst(amount);
        }
        inventory.decreaseNormalInventory(amount);
    }

    public String getName() {
        return name;
    }

    public int getPrice() {
        return price;
    }

    public Inventory getInventory() {
        return inventory;
    }

    public Promotion getPromotion() {
        return promotion;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Product product = (Product) o;
        return Objects.equals(name, product.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }
}

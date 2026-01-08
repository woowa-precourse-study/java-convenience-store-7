package store.domain;

import java.util.Objects;

public class Order {
    private final Product product;
    private final int amount;
    private final int promotionAmount;

    public Order(Product product, int amount, int promotionAmount) {
        this.product = product;
        this.amount = amount;
        this.promotionAmount = promotionAmount;
    }

    public int calculatePrice(){
        return product.getPrice()*amount;
    }

    public int addPromotion(int amount) {
        product.minusInventory(amount);
        return promotionAmount+amount;
    }

    public Product getProduct() {
        return product;
    }

    public int getAmount() {
        return amount;
    }

    public int getPromotionAmount() {
        return promotionAmount;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Order order = (Order) o;
        return Objects.equals(product, order.product);
    }

    @Override
    public int hashCode() {
        return Objects.hash(product);
    }
}

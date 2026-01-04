package store.domain;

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




}

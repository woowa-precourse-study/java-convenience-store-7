package store.domain;

import java.util.Objects;

public class Product {
    private final String name;
    private final int price;
    private final int inventory;
    private final Promotion promotion;

    public Product(String name, int price, int inventory, Promotion promotion) {
        this.name = name;
        this.price = price;
        this.inventory = inventory;
        this.promotion = promotion;
    }

    public String getName() {
        return name;
    }

    public int getPrice() {
        return price;
    }

    public int getInventory() {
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
        return Objects.equals(name, product.name) && Objects.equals(promotion, product.promotion);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, promotion);
    }
}

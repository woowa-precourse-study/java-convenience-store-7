package store.domain;

import java.util.Objects;

public class Order {
    private final String name;
    private final int amount;
    private final int price;
    private int freeAmount = 0;

    public Order(String name, int amount, int price) {
        this.name = name;
        this.amount = amount;
        this.price = price;
    }

    public void addFreeAmount(int amount){
        freeAmount+=amount;
    }

    public int getTotalPurchase(){
        return price*amount;
    }

    public int getPromotionTotal(){
        return price * freeAmount;
    }

    public int getFreeAmount() {
        return freeAmount;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Order order = (Order) o;
        return Objects.equals(name, order.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }
}

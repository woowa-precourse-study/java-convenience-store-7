package store.domain;

import java.util.ArrayList;
import java.util.List;

public class Orders {
    private final List<Order> orders = new ArrayList<>();
    private int membershipDiscount = 0;

    public void addOrder(Order order){
        orders.add(order);
    }

    public void calculateMemberShipDiscount(){
        int membership = orders.stream()
                .filter(o -> o.getFreeAmount()!=0)
                .mapToInt(Order::getTotalPurchase)
                .sum();
        membership = (int)(membership * 0.3);
        if (membership>8000){
            membershipDiscount=8000;
            return;
        }
        membershipDiscount=membership;
    }

    public int getTotalPrice(){
        return orders.stream()
                .mapToInt(Order::getTotalPurchase)
                .sum();
    }

}

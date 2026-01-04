package store.domain;

import java.util.ArrayList;
import java.util.List;

public class OrderGroup {


    private final List<Order> orders = new ArrayList<>();

    public void add(Order order) {
        orders.add(order);
    }

    public List<Order> getOrders() {
        return orders;
    }

    public int calculateTotal(){
        int total=0;
        for (Order order: orders){
            total+=order.calculatePrice();
        }
        return total;
    }


}

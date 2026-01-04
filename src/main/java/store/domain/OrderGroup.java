package store.domain;

import java.util.ArrayList;
import java.util.List;

public class OrderGroup {
    private final List<Order> orders = new ArrayList<>();

    public void add(Order order) {
        orders.add(order);
    }

}

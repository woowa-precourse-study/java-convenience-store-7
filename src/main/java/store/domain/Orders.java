package store.domain;

import java.util.ArrayList;
import java.util.List;

public class Orders {
    private final List<Order> orders = new ArrayList<>();
    private final int membershipDiscount = 0;

    public void calculateMemberShipDiscount(){
        // TODO : orders 중 freeAmount가 0이 아닌 애들만 가격 구해서 30% 최대 8000원
    }

}

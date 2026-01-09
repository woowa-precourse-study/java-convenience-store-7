package store.domain;

import java.util.ArrayList;
import java.util.List;

public class PromotionGroup {
    private final List<Promotion> promotions = new ArrayList<>();

    public void add(Promotion promotion){
        promotions.add(promotion);
    }

}

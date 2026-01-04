package store.domain;

import java.util.List;

public class PromotionGroup {
    private final List<Promotion> promotions;

    public PromotionGroup(List<Promotion> promotions) {
        this.promotions = promotions;
    }

    public void add(Promotion promotion){
        promotions.add(promotion);
    }
}

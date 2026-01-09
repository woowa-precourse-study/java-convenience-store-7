package store.domain;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class PromotionGroup {
    private final List<Promotion> promotions = new ArrayList<>();

    public void add(Promotion promotion){
        promotions.add(promotion);
    }

    public Promotion getOrCreate(Promotion promotion) {
        if (!promotions.contains(promotion)){
            promotions.add(promotion);
            return promotion;
        }
        return findByName(promotion.getName());
    }

    public Promotion findByName(String name){
        Optional<Promotion> promotion = promotions.stream()
                .filter(a -> a.getName().equals(name))
                .findFirst();

        return promotion.orElseThrow(
                () -> new IllegalArgumentException("[ERROR] 존재하지 않는 프로모션입니다.")
        );
    }

}

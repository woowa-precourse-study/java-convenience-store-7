package store.domain;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class PromotionGroup {
    private final List<Promotion> promotions=new ArrayList<>();

    public void add(Promotion promotion){
        promotions.add(promotion);
    }

    public Promotion findByName(String name){
        Optional<Promotion> promotion = promotions.stream()
                .filter(a -> a.getName().equals(name))
                .findFirst();

        return promotion.orElseThrow(
                () -> new IllegalArgumentException("[ERROR] 등록되지 않은 프로모션입니다.")
        );
    }

    public static boolean isValidPromotion(Promotion promotion,LocalDate today){
        if(promotion.getStart().isBefore(today) && promotion.getEnd().isAfter(today)){
            return true;
        }
        return false;
    }

}

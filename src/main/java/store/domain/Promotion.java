package store.domain;

import camp.nextstep.edu.missionutils.DateTimes;

import java.time.LocalDate;
import java.util.Objects;

public class Promotion {
    private final String name;
    private final int buy;
    private final int get;
    private final LocalDate start;
    private final LocalDate end;

    public Promotion(String name, int buy, int get, LocalDate start, LocalDate end) {
        this.name = name;
        this.buy = buy;
        this.get = get;
        this.start = start;
        this.end = end;
    }

    public boolean isPromotionAvailable(int amount){
        LocalDate today = DateTimes.now().toLocalDate();
        return (today.isAfter(start.minusDays(1)) && today.isBefore(end.plusDays(1)) && buy>=amount);
    }

    public int calculatePromotionAmount(int amount){
        return amount/buy;
    }
    public String getName() {
        return name;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Promotion promotion = (Promotion) o;
        return Objects.equals(name, promotion.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }
}

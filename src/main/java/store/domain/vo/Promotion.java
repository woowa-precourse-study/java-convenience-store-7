package store.domain.vo;

import java.util.Date;

public record Promotion(String name, Integer buyAmount, Integer getAmount,  Date start_date, Date end_date) {

}

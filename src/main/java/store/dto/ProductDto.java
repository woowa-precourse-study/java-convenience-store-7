package store.dto;

public class ProductDto {
    private final String name;
    private final int price;
    private final int inventory;
    private final String promotion;

    public ProductDto(String name, int price, int inventory, String promotion) {
        this.name = name;
        this.price = price;
        this.inventory = inventory;
        this.promotion = promotion;
    }

    public String getName() {
        return name;
    }

    public int getPrice() {
        return price;
    }

    public int getInventory() {
        return inventory;
    }

    public String getPromotion() {
        return promotion;
    }
}

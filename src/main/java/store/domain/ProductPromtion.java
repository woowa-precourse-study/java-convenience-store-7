package store.domain;

public class ProductPromtion {
    private int inventory;
    private final Promotion promotion;

    public ProductPromtion(int inventory, Promotion promotion) {
        this.inventory = inventory;
        this.promotion = promotion;
    }

    public int calculateInventory(int amount){
        if (inventory>amount){
            inventory-=amount;
            return 0;
        }
        return amount-inventory;


    }

    public int getInventory() {
        return inventory;
    }

    public int getBuy(){
        return promotion.getBuy();
    }

    public int getGet(){
        return promotion.getGet();
    }

    public Promotion getPromotion() {
        return promotion;
    }

    public boolean isValid(int amount){
        if (promotion.getBuy()>=amount && inventory!=0){
            return promotion.isValidPromotion();
        }
        return false;
    }
}

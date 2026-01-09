package store.domain;

public class Inventory {
    private int normal=0;
    private int promotion=0;

    public void addNormal(int amount){
        normal+=amount;
    }

    public void addPromotion(int amount){
        promotion += amount;
    }

    public void decreaseNormalInventory(int amount){
        if (normal<amount){
            throw new IllegalArgumentException("[ERROR] 재고 수량을 초과하여 구매할 수 없습니다. 다시 입력해 주세요.");
        }
        normal-=amount;
    }

    public void decreasePromotionInventoryFirst(int amount){
        // TODO: 프로모션 재고가 부족할 때, 정가 구매할지 물어보는 기능 추가 필요
        promotion-=amount;
        if (promotion<0){
            decreaseNormalInventory(Math.abs(promotion));
            promotion=0;
        }
    }

    public void validateInventoryEnough(int amount){
        if (normal+promotion<amount){
            throw new IllegalArgumentException("[ERROR] 재고 수량을 초과하여 구매할 수 없습니다. 다시 입력해 주세요.");
        }
    }

    public int getNormal() {
        return normal;
    }

    public int getPromotion() {
        return promotion;
    }
}

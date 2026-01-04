package store.domain.vo;

import java.util.List;

public class Product {
    private final String name;
    private final int price;
    private Integer inventory;
    private String promotion;
    private Integer promotionInventory;


    private Product(String name,int price,Integer inventory,String promotion, Integer promotionInventory){
        this.name=name;
        this.price=price;
        this.inventory=inventory;
        this.promotion=promotion;
        this.promotionInventory=promotionInventory;
    }

    public static Product from(String name,int price,Integer inventory,String promotion){
        if (promotion.equals("null")){
            return new Product(name, price,inventory, "null",0);
        }
        return new Product(name, price,0, promotion,inventory);
    }

    public void modify(Integer amount,String promotionType){
        if (promotionType.equals("null")){
            this.inventory=amount;
            return;
        }
        this.promotion=promotionType;
        this.promotionInventory=amount;
    }

    public String getPromotion(){
        return promotion;
    }

    public int getTotalInventory(){
        return inventory+promotionInventory;
    }

    public boolean isEnoughPromotionInventory(int amount){
        if (promotionInventory<amount){
            return false;
        }
        return true;

    }

    public int usePromotionInventory(int amount){
        return promotionInventory-amount;
    }

    public List<String> getInfo(boolean hasPromotion){
        if (hasPromotion){
            return List.of(name,Integer.toString(price),Integer.toString(promotionInventory),promotion);
        }
        return List.of(name,Integer.toString(price),Integer.toString(inventory),"");
    }

}

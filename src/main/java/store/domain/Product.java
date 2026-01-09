package store.domain;

import camp.nextstep.edu.missionutils.DateTimes;
import store.dto.ProductDto;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Product {
    private final String name;
    private final int price;
    private final Inventory inventory = new Inventory();
    private Promotion promotion = null;

    public Product(String name, int price) {
        this.name = name;
        this.price = price;
    }

    public Inventory getInventory(){
        return inventory;
    }

    public boolean canApplyPromtion(int amount){
        return (promotion!=null && promotion.isPromotionAvailable(amount));
    }

    public int getFreeAmount(int amount){
        return promotion.calculatePromotionAmount(amount);
    }

    public Order getOrder(int amount){
        return new Order(name,amount,price);
    }

    public void validateInventoryEnough(int amount){
        inventory.validateInventoryEnough(amount);

    }

    public List<ProductDto> getProductInfo(){
        List<ProductDto> dtos= new ArrayList<>();
        dtos.add(new ProductDto(name,price,inventory.getNormal(),""));
        if (promotion!=null){
            dtos.add(new ProductDto(name,price,inventory.getPromotion(),promotion.getName()));
        }
        return dtos;
    }

    public void addNormalInventory(int amount) {
        inventory.addNormal(amount);
    }

    public void addPromotionInventory(int amount) {
        inventory.addPromotion(amount);
    }

    public void addPromotion(Promotion newPromotion) {
        promotion = newPromotion;
    }

    public boolean hasPromotion(){
        return (promotion!=null);
    }


    public void decreaseInventory(int amount) {
        if (promotion != null && promotion.isPromotionAvailable(amount)) {
            inventory.decreasePromotionInventoryFirst(amount);
        }
        inventory.decreaseNormalInventory(amount);
    }

    public String getName() {
        return name;
    }

    public int getPrice() {
        return price;
    }


    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Product product = (Product) o;
        return Objects.equals(name, product.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }
}

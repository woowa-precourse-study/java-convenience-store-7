package store.domain;

import java.util.Objects;

public class Product {
    private final String name;
    private final int price;
    private int inventory;
    private ProductPromtion productPromtion;

    private Product(String name, int price, int inventory,ProductPromtion productPromtion) {
        this.name = name;
        this.price = price;
        this.inventory = inventory;
        this.productPromtion=productPromtion;
    }

    public static Product from(String name, int price, int inventory){
        return new Product(name,price,inventory,null);
    }

    public void add(ProductPromtion promtion){
        productPromtion=promtion;
    }

    public int getTotalInventory(){
        if (productPromtion!=null){
            return inventory+productPromtion.getInventory();
        }
        return inventory;
    }


    public void minusInventory(int amount){
        if (productPromtion!=null){
            inventory-=productPromtion.calculateInventory(amount);
        }
    }

    public boolean isPromotion(int amount){
        if (productPromtion!=null){
            return productPromtion.isValid(amount);
        }
        return false;
    }
    public int getBuy(){
        return productPromtion.getBuy();
    }

    public int getGet(){
        return productPromtion.getGet();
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

    public ProductPromtion getProductPromtion() {
        return productPromtion;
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

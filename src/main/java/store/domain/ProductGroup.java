package store.domain;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class ProductGroup {
    private final List<Product> allProducts=new ArrayList<>();
    private final List<Product> promotionProducts=new ArrayList<>();

    public void add(Product product){
        allProducts.add(product);
    }

    public void addPromotion(Product product){
        promotionProducts.add(product);
    }

    public List<Product> getProducts() {
        return allProducts;
    }

    public List<Product> getPromotionProducts() {
        return promotionProducts;
    }

    public void addOmittedProduct(){
        Set<Product> p1= new HashSet<>(promotionProducts);
        Set<Product> p2= new HashSet<>(allProducts);
        p1.retainAll(p2);
        for (Product p:p1){
            allProducts.add(new Product(p.getName(),p.getPrice(),0,null));
        }
    }

    public Product validateExist(String name){
        for (Product product:allProducts){
            if(product.getName().equals(name)){
                return product;
            }
        }
        throw new IllegalArgumentException("[ERROR] 존재하지 않는 상품입니다. 다시 입력해 주세요.");
    }

    public void validateInventory(String name,int amount){
        int inventory=0;
        for (Product product:allProducts){
            if(product.getName().equals(name)){
                inventory+=product.getInventory();
            }
        }

        if (inventory<amount){
            throw new IllegalArgumentException("[ERROR] 재고 수량을 초과하여 구매할 수 없습니다. 다시 입력해 주세요.");
        }
    }

}

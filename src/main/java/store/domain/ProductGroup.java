package store.domain;

import java.util.*;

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

    public Product findByName(String name){
        Optional<Product> product = allProducts.stream()
                .filter(a -> a.getName().equals(name))
                .findFirst();

        return product.orElseThrow(
                () -> new IllegalArgumentException("[ERROR] 존재하지 않는 상품입니다. 다시 입력해 주세요.")
        );
    }

    public boolean isPromotion(String name){
        for (Product product:allProducts){
            if(product.getName().equals(name) && promotionProducts.contains(product)){
                return true;
            }
        }
        return false;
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

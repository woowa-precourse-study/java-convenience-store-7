package store.domain;

import java.util.ArrayList;
import java.util.List;

public class ProductGroup {
    private final List<Product> products=new ArrayList<>();
    private final List<PromotionProduct> promotionProducts=new ArrayList<>();

    public void add(Product product){
        products.add(product);
    }

    public void addPromotion(PromotionProduct promotionProduct){
        promotionProducts.add(promotionProduct);
    }

    public List<Product> getProducts() {
        return products;
    }

    public List<PromotionProduct> getPromotionProducts() {
        return promotionProducts;
    }

    public void addOmittedProduct(){
        for (PromotionProduct p:promotionProducts){
            Product promotionProduct=p.getProduct();
            if (!products.contains(promotionProduct)){
                products.add(new Product(promotionProduct.getName(), promotionProduct.getPrice(),0));
            }
        }
    }

    public void validateExist(String name){
        for (Product product:products){
            if(product.getName().equals(name)){
                return;
            }
        }
        throw new IllegalArgumentException("[ERROR] 존재하지 않는 상품입니다. 다시 입력해 주세요.");
    }

    public void validateInventory(String name,int amount){
        int inventory=0;
        for (Product product:products){
            if(product.getName().equals(name)){
                inventory+=product.getInventory();
            }
        }

        for (PromotionProduct p:promotionProducts){
            Product product=p.getProduct();
            if(product.getName().equals(name)){
                inventory+=product.getInventory();
            }
        }

        if (inventory<amount){
            throw new IllegalArgumentException("[ERROR] 재고 수량을 초과하여 구매할 수 없습니다. 다시 입력해 주세요.");
        }
    }

    public boolean isPromotion(){
        // TODO: 프로모션 promotionProducts에 상품 있는지 (+ 재고 있는지)

        return false;
    }
}

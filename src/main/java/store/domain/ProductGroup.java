package store.domain;

import java.util.List;

public class ProductGroup {
    private final List<Product> products;
    private final List<Product> promotionProducts;

    public ProductGroup(List<Product> products, List<Product> promotionProducts) {
        this.products = products;
        this.promotionProducts = promotionProducts;
    }

    public void add(Product product){
        products.add(product);
    }

    public void addPromotion(Product product){
        promotionProducts.add(product);
    }

    public void validateExist(String name){
        for (Product product:products){
            if(product.getName().equals(name)){
                return;
            }
        }
        throw new IllegalArgumentException("[ERROR] 존재하지 않는 상품입니다. 다시 입력해 주세요.");
    }

    public boolean isPromotion(){
        // TODO: 프로모션 promotionProducts에 상품 있는지 (+ 재고 있는지)

        return false;
    }
}

package store.controller;


import store.domain.Product;
import store.domain.ProductGroup;
import store.domain.PromotionProduct;

import java.text.DecimalFormat;

public class OutputView {
    public static void printProduct(ProductGroup products) {
        System.out.println("안녕하세요. W편의점입니다.\n현재 보유하고 있는 상품입니다.\n");
        DecimalFormat f1 = new DecimalFormat("###,###");
        for (Product product : products.getProducts()) {
            if (product.getInventory() == 0) {
                System.out.printf("- %s %s원 재고 없음\n", product.getName(), f1.format(product.getPrice()));
            }
            System.out.printf("- %s %s원 %s개\n", product.getName(), f1.format(product.getPrice()), product.getInventory());
        }

        for (PromotionProduct promotionProduct : products.getPromotionProducts()) {
            Product product = promotionProduct.getProduct();
            if (product.getInventory() == 0) {
                System.out.printf("- %s %s원 재고 없음 %s\n", product.getName(),
                        f1.format(product.getPrice()), promotionProduct.getPromotion().getName());
            }
            System.out.printf("- %s %s원 %s개 %s\n", product.getName(), f1.format(product.getPrice()),
                    product.getInventory(), promotionProduct.getPromotion().getName());
        }
        System.out.println();
    }

    public static void printTotal(int total) {
        DecimalFormat f1 = new DecimalFormat("###,###");
        System.out.println("내실돈         " + f1.format(total));
    }
}

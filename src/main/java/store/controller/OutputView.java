package store.controller;


import store.domain.Product;
import store.domain.ProductGroup;
import store.domain.ProductPromtion;

import java.text.DecimalFormat;

public class OutputView {
    public static void printProduct(ProductGroup products) {
        System.out.println("안녕하세요. W편의점입니다.\n현재 보유하고 있는 상품입니다.\n");
        DecimalFormat f1 = new DecimalFormat("###,###");
        for (Product product : products.getProducts()) {
            ProductPromtion productPromtion = product.getProductPromtion();
            if (productPromtion != null) {
                String inventory=(productPromtion.getInventory() != 0) ? String.valueOf(productPromtion.getInventory())+"개":"재고 없음";
                System.out.printf("- %s %s원 %s %s\n", product.getName(), f1.format(product.getPrice()),
                        inventory,productPromtion.getPromotion().getName());
            }
            String inventory=(product.getInventory() != 0) ? String.valueOf(product.getInventory())+"개":"재고 없음";
            System.out.printf("- %s %s원 %s\n", product.getName(), f1.format(product.getPrice()), inventory);
        }

        System.out.println();
    }

    public static void printTotal(int total) {
        DecimalFormat f1 = new DecimalFormat("###,###");
        System.out.println("내실돈         " + f1.format(total));
    }
}

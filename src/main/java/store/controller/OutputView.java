package store.controller;


import store.domain.Product;
import store.domain.ProductGroup;

import java.text.DecimalFormat;

public class OutputView {
    public static void printProduct(ProductGroup products) {
        System.out.println("안녕하세요. W편의점입니다.\n현재 보유하고 있는 상품입니다.\n");
        DecimalFormat f1 = new DecimalFormat("###,###");
        for (Product product : products.getProducts()) {
            String inventory="재고 없음";
            String promotion="";
            if (product.getInventory() != 0) {
                inventory=String.valueOf(product.getInventory())+"개";
            }
            if (product.getPromotion() != null) {
                promotion=product.getPromotion().getName();
            }
            System.out.printf("- %s %s원 %s %s\n", product.getName(), f1.format(product.getPrice()), inventory,promotion);
        }

        System.out.println();
    }

    public static void printTotal(int total) {
        DecimalFormat f1 = new DecimalFormat("###,###");
        System.out.println("내실돈         " + f1.format(total));
    }
}

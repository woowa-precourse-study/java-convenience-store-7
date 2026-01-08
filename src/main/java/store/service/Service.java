package store.service;

import store.domain.*;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Service {

    public void applyPromotion(Order order){
        Product product = order.getProduct();
        int amount=product.getGet();
        order.addPromotion(amount);
    }

    public void readProductFile(ProductGroup products) {
        try {
            BufferedReader br = Files.newBufferedReader(Path.of("src/main/resources/products.md"));
            br.readLine(); // header skip

            String line;
            while ((line = br.readLine()) != null) {
                String[] cols = line.split(",");
                if (cols[3].equals("null")) {
                    products.add(Product.from(cols[0], Integer.parseInt(cols[1]), Integer.parseInt(cols[2])));
                }
            }
        } catch (IOException e) {
            throw new IllegalStateException("파일을 읽는데 오류가 발생했습니다.");
        }
    }

    public void readProductFileEnrollPromotion(ProductGroup products, PromotionGroup promotions) {
        try {
            BufferedReader br = Files.newBufferedReader(Path.of("src/main/resources/products.md"));
            br.readLine(); // header skip

            String line;
            while ((line = br.readLine()) != null) {
                String[] cols = line.split(",");
                if (!cols[3].equals("null")) {
                    Product product;
                    try{
                        product=products.findByName(cols[0]);
                    } catch (IllegalArgumentException e){
                        product=Product.from(cols[0],Integer.parseInt(cols[1]),0);
                        products.add(product);
                    }
                    product.add(new ProductPromtion(Integer.parseInt(cols[2]),promotions.findByName(cols[3])));
                }
            }
        } catch (IOException e) {
            throw new IllegalStateException("파일을 읽는데 오류가 발생했습니다.");
        }
    }

    public void readPromotionFile(PromotionGroup promotions) {
        try {
            BufferedReader br = Files.newBufferedReader(Path.of("src/main/resources/promotions.md"));
            br.readLine(); // header skip

            String line;
            DateTimeFormatter p1 = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            while ((line = br.readLine()) != null) {
                String[] cols = line.split(",");
                promotions.add(new Promotion(cols[0],
                        Integer.parseInt(cols[1]), Integer.parseInt(cols[2]),
                        LocalDate.parse(cols[3], p1), LocalDate.parse(cols[4], p1)));

            }
        } catch (IOException e) {
            throw new IllegalStateException("파일을 읽는데 오류가 발생했습니다.");
        }
    }
}

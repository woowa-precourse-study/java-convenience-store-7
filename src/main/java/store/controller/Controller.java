package store.controller;

import store.domain.Product;
import store.domain.ProductGroup;
import store.domain.Promotion;
import store.domain.PromotionGroup;
import store.dto.ProductDto;
import store.exception.Validator;
import store.service.Service;
import store.utils.Parser;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

public class Controller {
    private final InputView inputView;
    private final Service service;
    private final ProductGroup productGroup = new ProductGroup();
    static final int MAX_RETRY = 10;

    public Controller(Service service) {
        this.inputView = new InputView();
        this.service = service;
    }

    public void run() {
        PromotionGroup promotionGroup = readPromotionFile();
        readProductFile(promotionGroup);

        List<Product> products = productGroup.getProducts();
        List<ProductDto> productDtos = new ArrayList<>();
        for (Product product:products){
            productDtos .addAll(product.getProductInfo());
        }

        OutputView.printProducts(productDtos);

        // 단일 입력
        doRetry(() -> {
            List<String> inputs = inputView.readPurchase();
            for (String input:inputs){
                input=input.substring(1,input.length()-1);
                List<String> parsedInputs = Parser.splitBy(input,"-");
                Validator.validateParsedSize(parsedInputs,2);
                Validator.validatePositiveNumber(parsedInputs.get(1));
                productGroup.findByName(parsedInputs.get(0));
            }
            return "";
        });


    }

    public PromotionGroup readPromotionFile() {
        PromotionGroup promotionGroup = new PromotionGroup();
        DateTimeFormatter p1 = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        try{
            BufferedReader br = Files.newBufferedReader(Path.of("src/main/resources/promotions.md"));
            br.readLine(); // header skip

            String line;
            while((line=br.readLine())!=null){

                String[] cols = line.split(",");

                promotionGroup.add(new Promotion(cols[0],
                        Integer.parseInt(cols[1]),
                        Integer.parseInt(cols[2]),
                        LocalDate.parse(cols[3],p1),
                        LocalDate.parse(cols[4],p1)));
            }
        } catch (IOException e) {
            throw new IllegalStateException("파일을 읽는데 오류가 발생했습니다.");
        }
        return promotionGroup;
    }



    public void readProductFile(PromotionGroup promotionGroup) {
        try{
            BufferedReader br = Files.newBufferedReader(Path.of("src/main/resources/products.md"));
            br.readLine(); // header skip

            String line;
            while((line=br.readLine())!=null){

                String[] cols = line.split(",");

                Product product = productGroup.getOrCreate(new Product(cols[0],Integer.parseInt(cols[1])));

                if (cols[3].equals("null")){
                    product.addNormalInventory(Integer.parseInt(cols[2]));
                    continue;
                }
                product.addPromotionInventory(Integer.parseInt(cols[2]));
                product.addPromotion(promotionGroup.findByName(cols[3]));

            }
        } catch (IOException e) {
            throw new IllegalStateException("파일을 읽는데 오류가 발생했습니다.");
        }
    }

    private <T> T doRetry(Supplier<T> action) {
        int retry = 0;
        while (true) {
            try {
                return action.get();
            } catch (IllegalArgumentException e) {
                retry++;
                System.out.println(e.getMessage());

                if (retry >= MAX_RETRY) {
                    throw new IllegalStateException("입력 횟수를 초과했습니다.");
                }
            }
        }
    }




}


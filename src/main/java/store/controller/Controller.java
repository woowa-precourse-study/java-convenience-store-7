package store.controller;

import camp.nextstep.edu.missionutils.Console;
import store.domain.*;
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
    static final int MAX_RETRY = 10;

    public Controller(Service service) {
        this.inputView = new InputView();
        this.service = service;
    }

    public void run() {
        PromotionGroup promotions = new PromotionGroup();
        ProductGroup products = new ProductGroup();

        readPromotionFile(promotions);
        readProductFile(products, promotions);
        products.addOmittedProduct();

        OutputView.printProduct(products);

        doRetryOrder(products);

    }

    private void enrollUserOrder(ProductGroup products) {
        List<String> input = inputView.readProduct();
        int amount = 0;
        for (String ip : input) {
            if (ip.length()<2){
                throw new IllegalArgumentException("[ERROR] 잘못된 입력입니다. 다시 입력해 주세요.");
            }
            ip = ip.substring(1, ip.length() - 1);
            List<String> parsed = Parser.splitBy(ip, "-");
            if (parsed.size() != 2) {
                throw new IllegalArgumentException("[ERROR] 잘못된 입력입니다. 다시 입력해 주세요.");
            }
            amount = Validator.validatePositiveNumber(parsed.get(1));
            products.validateExist(parsed.get(0));
            products.validateInventory(parsed.get(0),amount);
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
                    throw new IllegalStateException("[ERROR] 입력 횟수를 초과했습니다.");
                }
            }
        }
    }

    private void doRetryOrder(ProductGroup products) {
        int retry = 0;
        while (true) {
            try {
                enrollUserOrder(products);
            } catch (IllegalArgumentException e) {
                retry++;
                System.out.println(e.getMessage());

                if (retry >= MAX_RETRY) {
                    throw new IllegalStateException("[ERROR] 입력 횟수를 초과했습니다.");
                }
            }
        }
    }

    public void readProductFile(ProductGroup products, PromotionGroup promotions) {
        try {
            BufferedReader br = Files.newBufferedReader(Path.of("src/main/resources/products.md"));
            br.readLine(); // header skip

            String line;
            while ((line = br.readLine()) != null) {
                String[] cols = line.split(",");
                if (cols[3].equals("null")) {
                    products.add(new Product(cols[0], Integer.parseInt(cols[1]), Integer.parseInt(cols[2])));
                    continue;
                }
                Product product = new Product(cols[0], Integer.parseInt(cols[1]), Integer.parseInt(cols[2]));
                products.addPromotion(new PromotionProduct(product, promotions.findByName(cols[3])));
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


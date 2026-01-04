package store.controller;

import camp.nextstep.edu.missionutils.Console;
import store.domain.*;
import store.exception.Validator;
import store.service.Service;
import store.utils.Parser;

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
        OrderGroup orders = new OrderGroup();

        service.readPromotionFile(promotions);
        service.readProductFile(products, promotions);
        products.addOmittedProduct();

        OutputView.printProduct(products);

        doRetryOrder(products, orders);


    }

    public void enrollUserOrder(ProductGroup products, OrderGroup orders) {
        List<String> input = inputView.readProduct();
        int amount = 0;
        for (String ip : input) {
            validateParsedSize(ip.length() < 2);
            ip = ip.substring(1, ip.length() - 1);
            List<String> parsed = Parser.splitBy(ip, "-");
            validateParsedSize(parsed.size() != 2);
            amount = Validator.validatePositiveNumber(parsed.get(1));
            Product product = products.validateExist(parsed.get(0));
            products.validateInventory(parsed.get(0), amount);

            Promotion promotion = products.getProductPromotion(product);
            if (promotion != null) {
//                String d=doRetry(inputView::readPromotion);
            }
            orders.add(new Order(product, amount, 0));
        }
    }


    private static void validateParsedSize(boolean ip) {
        if (ip) {
            throw new IllegalArgumentException("[ERROR] 잘못된 입력입니다. 다시 입력해 주세요.");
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

    private void doRetryOrder(ProductGroup products, OrderGroup orders) {
        int retry = 0;
        while (true) {
            try {
                enrollUserOrder(products, orders);

            } catch (IllegalArgumentException e) {
                retry++;
                System.out.println(e.getMessage());

                if (retry >= MAX_RETRY) {
                    throw new IllegalStateException("[ERROR] 입력 횟수를 초과했습니다.");
                }
            }
        }
    }


}


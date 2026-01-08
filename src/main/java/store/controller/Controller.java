package store.controller;

import camp.nextstep.edu.missionutils.DateTimes;
import store.domain.*;
import store.exception.Validator;
import store.service.Service;
import store.utils.Parser;

import java.time.LocalDate;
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
        service.readProductFile(products);
        service.readProductFileEnrollPromotion(products, promotions);

        OutputView.printProduct(products);
        doRetryOrder(products, orders);

        LocalDate now = DateTimes.now().toLocalDate();

        for (Order order:orders.getOrders()){
            Product product=order.getProduct();
            if (product.isPromotion(order.getAmount()) && inputView.readPromotion(product)){
                service.applyPromotion(order);
                ;

            }




        }

        int total=orders.calculateTotal();
        OutputView.printTotal(total);

    }

    public OrderGroup enrollUserOrder(ProductGroup products,OrderGroup orders) {

        List<String> input = inputView.readProduct();
        int amount = 0;
        for (String ip : input) {
            validateParsedSize(ip.length() < 2);
            ip = ip.substring(1, ip.length() - 1);

            List<String> parsed = Parser.splitBy(ip, "-");
            validateParsedSize(parsed.size() != 2);

            amount = Validator.validatePositiveNumber(parsed.get(1));
            Product product=products.findByName(parsed.get(0));
            products.validateInventory(parsed.get(0), amount);

            orders.add(new Order(product, amount, 0));
        }
        return orders;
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
                break;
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


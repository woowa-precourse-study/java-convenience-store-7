package store.controller;

import store.domain.Order;
import store.domain.Orders;
import store.domain.Product;
import store.domain.ProductGroup;
import store.dto.ProductDto;
import store.exception.Validator;
import store.service.Service;
import store.utils.Parser;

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
        List<ProductDto> productDtos = service.getProductDtos(productGroup);

        while(true){
            OutputView.printProducts(productDtos);

            Orders orders = doRetry(() -> {
                List<String> inputs = inputView.readPurchase();
                Orders newOrders = new Orders();

                for (String input:inputs){
                    List<String> parsedInputs = getParsedInputs(input);

                    int amount = Validator.validatePositiveNumber(parsedInputs.get(1));
                    Product product = productGroup.findByName(parsedInputs.get(0));
                    product.validateInventoryEnough(amount);

                    Order order = new Order(product.getName(),amount,product.getPrice());

                    if (product.canApplyPromtion(amount)){
                        String response = inputView.readPromotion(product.getName());
                        order.addFreeAmount(product.getFreeAmount(amount));
                    }

                    // TODO : 재고 감소
                    productGroup.purchase(product,amount);

                    newOrders.addOrder(order);
                }
                return newOrders;

            });

            if (inputView.readMemberShip().equals("Y")){
                orders.calculateMemberShipDiscount();
            }

            OutputView.printTotalPrice(orders.getTotalPrice());
            if (inputView.readAdditionalPurchase().equals("N")){
                break;
            }
        }

    }

    private List<String> getParsedInputs(String input) {
        if (input.length()<2){
            throw new IllegalArgumentException("[ERROR] 잘못된 입력입니다. 다시 입력해 주세요");
        }
        input = input.substring(1, input.length()-1);
        List<String> parsedInputs = Parser.splitBy(input,"-");
        Validator.validateParsedSize(parsedInputs,2);
        return parsedInputs;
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


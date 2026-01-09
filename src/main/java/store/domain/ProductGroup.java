package store.domain;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ProductGroup {
    private final List<Product> products = new ArrayList<>();
    private final List<Order> orders = new ArrayList<>();
    private final int membershipDiscount = 0;

    public void addProduct(Product product){
        products.add(product);
    }

    public List<Product> getProducts(){
        return products;
    }

    public void purchase(Product product,int amount){
        Order order = new Order(product.getName(),amount,product.getPrice());
        orders.add(order);
    }

    public Product getOrCreate(Product product) {
        if (!products.contains(product)){
            products.add(product);
            return product;
        }
        return findByName(product.getName());
    }

    public Product findByName(String name){
        Optional<Product> product = products.stream()
                .filter(a -> a.getName().equals(name))
                .findFirst();

        return product.orElseThrow(
                () -> new IllegalArgumentException("[ERROR] 존재하지 않는 상품입니다. 다시 입력해 주세요.")
        );
    }

    public void calculateMemberShipDiscount(){
        // TODO : orders 중 freeAmount가 0이 아닌 애들만 가격 구해서 30% 최대 8000원
    }

    public int getTotalPrice(){
        return orders.stream()
                .mapToInt(Order::getTotalPurchase)
                .sum();
    }

}

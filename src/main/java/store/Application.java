package store;

import camp.nextstep.edu.missionutils.Console;
import camp.nextstep.edu.missionutils.DateTimes;
import store.domain.Order;
import store.domain.vo.Product;
import store.domain.vo.Promotion;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Application {
    public static void main(String[] args) {

        System.out.println("안녕하세요. W편의점입니다.\n현재 보유하고 있는 상품입니다.\n");

        Map<String,Product> products=new LinkedHashMap<>();
        try{
            BufferedReader br = Files.newBufferedReader(Path.of("src/main/resources/products.md"));
            br.readLine(); // header skip

            String line;
            while((line=br.readLine())!=null){

                String[] cols = line.split(",");
                if (cols[2].equals("재고 없음")){
                    cols[2]="0";
                }

                if (!products.containsKey(cols[0])){
                    Product product=Product.from(
                            cols[0],
                            Integer.parseInt(cols[1]),
                            Integer.parseInt(cols[2]),
                            cols[3]
                    );
                    products.put(cols[0],product);
                    continue;
                }
                products.get(cols[0]).modify(Integer.parseInt(cols[2]),cols[3]);

            }
        } catch (IOException e) {
            throw new IllegalStateException("파일을 읽는데 오류가 발생했습니다.");
        }

        Map<String,Promotion> promotions=new LinkedHashMap();
        try{
            BufferedReader br = Files.newBufferedReader(Path.of("src/main/resources/promotions.md"));
            br.readLine(); // header skip

            String line;
            while((line=br.readLine())!=null){

                String[] cols = line.split(",");
                SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
                Promotion promotion=new Promotion(
                        cols[0],
                        Integer.parseInt(cols[1]),
                        Integer.parseInt(cols[2]),
                        formatter.parse(cols[3]),
                        formatter.parse(cols[4])
                );
                promotions.put(cols[0],promotion);
            }
        } catch (IOException | ParseException e) {
            throw new IllegalStateException("파일을 읽는데 오류가 발생했습니다.");
        }

        // 편의점 출력
        DecimalFormat formatter = new DecimalFormat("#,##0");
        for (String productName:products.keySet()){
            String inventoryCount="재고 없음";
            if (!String.valueOf(products.get(productName).getPromotion()).equals("null")){
                List<String> product=products.get(productName).getInfo(true);
                if (!product.get(2).equals("0")){
                    inventoryCount=product.get(2)+"개";
                }
                System.out.println(String.format("- %s %s원 %s %s",product.get(0), formatter.format(Integer.parseInt(product.get(1))),inventoryCount,product.get(3)));
            }

            inventoryCount="재고 없음";
            List<String> product=products.get(productName).getInfo(false);
            if (!product.get(2).equals("0")){
                inventoryCount=product.get(2)+"개";
            }
            System.out.println(String.format("- %s %s원 %s",product.get(0), formatter.format(Integer.parseInt(product.get(1))),inventoryCount));

        }



        System.out.println("구매하실 상품명과 수량을 입력해주세요. (예: [사이다-2],[감자칩-1])");
        int count=1;
        List<String> productAndAmount=null;
        while (productAndAmount!=null && count<=10){
            productAndAmount=List.of(Console.readLine().split(","));
            Pattern pattern=Pattern.compile("^\\[[\s+]-[0-9+]\\]");
            for (String order:productAndAmount){
                Matcher matcher=pattern.matcher(order);
                if (!matcher.find()){
                    System.out.println("[ERROR] 올바르지 않은 형식으로 입력했습니다. 다시 입력해주세요.");
                }
            }
            count++;
        }

        // 주문 등록
        List<Order> orders=new ArrayList<>();
        for (String product:productAndAmount){
            List<String> str=List.of(product.split("-"));
            String productName=str.get(0);
            int amount=Integer.parseInt(str.get(1));
            // 상품 확인
            if (!products.containsKey(productName)){
                throw new IllegalArgumentException("[ERROR] 존재하지 않는 상품입니다. 다시 입력해주세요.");
            }
            Product currProduct=products.get(productName);

            // 재고 확인
            if (currProduct.getTotalInventory()<amount){
                throw new IllegalArgumentException("[ERROR] 재고 수량을 초과하여 구매할 수 없습니다. 다시 입력해주세요.");
            }

            // 프로모션 확인
            LocalDateTime todayDateTime= DateTimes.now();
            SimpleDateFormat f1 = new SimpleDateFormat("yyyy-MM-dd");
            Date today;
            try {
                today = f1.parse(String.valueOf(todayDateTime));
            } catch (ParseException e) {
                throw new RuntimeException(e);
            }
            String promotionName=currProduct.getPromotion();
            if (promotions.containsKey(promotionName)){
                Promotion currPromotion=promotions.get(promotionName);
                if (currPromotion.start_date().before(today) && currPromotion.end_date().after(today)){
                    // TODO:프로모션 적용 코드 (적용 된다, 적용 안된다) 에 따른 안내 멘트도 출력하기

                    //1) 현재 오렌지 주스은(는) 1개를 무료로 더 받을 수 있습니다. 추가하시겠습니까? (Y/N)
                    if (currProduct.isEnoughPromotionInventory(amount)){
                        System.out.println((String.format("현재 %s은(는) %d개를 무료로 더 받을 수 있습니다. 추가하시겠습니까? (Y/N)"),promotionName,currPromotion.getAmount());

                        count=1;
                        String additionalProduct=null;
                        while (additionalProduct==null && count<=10){
                            additionalProduct=Console.readLine();
                            if (additionalProduct.equals("Y") || additionalProduct.equals("N")){
                                break;
                            }
                            System.out.println("[ERROR] 올바르지 않은 형식으로 입력했습니다. 다시 입력해주세요.");
                            additionalProduct=null;
                            count++;
                        }
                        if (additionalProduct==null){
                            return;
                        }

                        if (additionalProduct.equals("Y")){

                        }

                    }

                    //2) 현재 콜라 4개는 프로모션 할인이 적용되지 않습니다. 그래도 구매하시겠습니까? (Y/N)


                }
            }
            Order order=Order.buyOrder(productName,amount);
            orders.add(order);
        }



        System.out.println("맴버십 할인을 받으시겠습니까? (Y/N)");
        count=1;
        String membership=null;
        while (membership==null && count<=10){
            membership=Console.readLine();
            if (membership.equals("Y") || membership.equals("N")){
                break;
            }
            System.out.println("[ERROR] 올바르지 않은 형식으로 입력했습니다. 다시 입력해주세요.");
            membership=null;
            count++;
        }

        // 금액 계산


        System.out.println("감사합니다. 구매하고 싶은 다른 상품이 있나요? (Y/N)");
        count=1;
        String additionalPurchase=null;
        while (additionalPurchase==null && count<=10){
            additionalPurchase=Console.readLine();
            if (additionalPurchase.equals("Y") || additionalPurchase.equals("N")){
                break;
            }
            System.out.println("[ERROR] 올바르지 않은 형식으로 입력했습니다. 다시 입력해주세요.");
            additionalPurchase=null;
            count++;
        }




    }
}

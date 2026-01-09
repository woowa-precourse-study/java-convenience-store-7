package store.controller;


import store.dto.ProductDto;

import java.text.DecimalFormat;
import java.util.List;

public class OutputView {
    public static void printProducts(List<ProductDto> productDtos){
        System.out.println("안녕하세요. W 편의점입니다.\n보유하고 있는 상품입니다.");
        DecimalFormat df = new DecimalFormat("###,###");

        for (ProductDto dto : productDtos){
            String price = df.format(dto.getPrice());
            if (dto.getInventory()==0){
                System.out.printf("- %s %s원 재고 없음 %s\n",dto.getName(),price,dto.getPromotion());
                continue;
            }
            System.out.printf("- %s %s원 %d개 %s\n",dto.getName(),price,dto.getInventory(),dto.getPromotion());
        }

    }

    public static void printTotalPrice(int total){
        DecimalFormat df = new DecimalFormat("###,###");
        System.out.printf("내실돈      %s원\n",df.format(total));
    }
}

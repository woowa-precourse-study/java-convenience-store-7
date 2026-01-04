package store.controller;

import store.domain.vo.Product;
import store.service.StoreService;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

public class StoreController {

    private final InputView inputView;
    private final StoreService storeService;

    public StoreController(StoreService storeService) {
        this.inputView = new InputView();
        this.storeService=storeService;
    }

    public void startStore(){
        Map<String, Product> products=storeService.readProductFile();
        List<String> purchase=new ArrayList<>();
        int count=0;
        inputView.printCurrentItems(products);
        while(purchase.isEmpty() && count<=10){
            try{
                purchase=inputView.readPurchase(products);
            } catch(IllegalArgumentException | NoSuchElementException e){
                System.out.println("[ERROR] 올바르지 않은 형식으로 입력했습니다. 다시 입력해주세요.");
            }
            count++;
        }




    }



    private void refreshProductFile(){

    }


}

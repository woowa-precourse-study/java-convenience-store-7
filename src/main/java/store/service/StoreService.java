package store.service;

import store.domain.vo.Product;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;

public class StoreService {

    public Map<String, Product> readProductFile(){
        Map<String, Product> products=new LinkedHashMap<>();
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

        return products;
    }

}

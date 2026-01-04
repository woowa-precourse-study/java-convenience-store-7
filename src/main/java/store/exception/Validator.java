//package store.exception;
//
//import camp.nextstep.edu.missionutils.Console;
//
//import java.util.List;
//import java.util.regex.Matcher;
//import java.util.regex.Pattern;
//
//public class Validator {
//
//
//    public List<String> validate(){
//        productAndAmount= List.of(Console.readLine().split(","));
//        Pattern pattern=Pattern.compile("^\\[[\s+]-[0-9+]\\]");
//        for (String order:productAndAmount){
//            Matcher matcher=pattern.matcher(order);
//            if (!matcher.find()){
//                System.out.println("[ERROR] 올바르지 않은 형식으로 입력했습니다. 다시 입력해주세요.");
//            }
//        }
//    }
//}

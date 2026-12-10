package core.java.model;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<String> names = List.of("Nazar", "Eldar", "hasan");
        // case1
//        names.forEach(name -> System.out.println(name));
//    case 2
//        names.forEach(System.out::println);

//        case 3
//        names.forEach(name -> {
//            System.out.println(name.toUpperCase() + " new");
//
//        });
        List<String> ages = List.of("23", " 24", " 21", "453", "234", "121", "1", "234", "12", "42", "1", "342", "1", "2", " 4", "1", "40");
        List<Integer> test = ages.stream().map(Integer::parseInt).toList();
        
    }
}

package Work;

import java.sql.SQLOutput;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

public class Methods {
    public static void main(String[] args) {


        //filter(predicate)
           //boolean value function
           //e-> e> 10


        //map(Function)
        /*

             each element operations

        */

        List<String> names = List.of("Vinay", "Vimal", "Pinto", "Kajal", "Deepika", "Rakesh", "Deepti");
        List<String> newNames = names.stream().filter(e->e.startsWith("V")).collect(Collectors.toList());
        System.out.println(newNames);


        List<Integer> numbers = List.of(12, 36, 2, 4, 5 ,6, 89, 56, 1);
        List<Integer> newNumbers = numbers.stream().map(i-> i*i).collect(Collectors.toList());
        System.out.println(newNumbers);

        names.stream().forEach(
                e->{
                    System.out.println(e);
                } );

        newNames.stream().forEach(System.out::println);

        //sorted

        numbers.stream().sorted().forEach(System.out::println);

        Integer integer = numbers.stream().min((x,y) -> x.compareTo(y)).get();
        System.out.println("min"+integer);

        Integer integer1 = numbers.stream().max((x,y) -> x.compareTo(y)).get();
        System.out.println("max"+integer1);
    }
}

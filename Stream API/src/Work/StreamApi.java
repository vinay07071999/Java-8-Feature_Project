package Work;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamApi
{
    public static void main(String[] args) {


        //Q)create a list and filter all even numbers from list

        List<Integer> list1= List.of(2, 4, 50, 21, 22, 89);
        //list1.add(23);

        List<Integer> list2 = new ArrayList<>();
        list2.add(15);
        list2.add(12);
        list2.add(13);
        list2.add(78);
        list2.add(24);

        List<Integer> list3 = Arrays.asList(45,15,78,91,56,40);


        //list1
        //without stream
        List<Integer> listEven = new ArrayList<>();

        for (Integer i :list1)
        {
            if (i % 2 == 0){
                listEven.add(i);
            }
        }
        System.out.println(list1);
        System.out.println(listEven);

        //using stream
//        Stream<Integer> stream = list1.stream();
//        List<Integer> newList = stream.filter(i-> i % 2 == 0).collect(Collectors.toList());
//        System.out.println(newList);

        List<Integer> newlist = list1.stream().filter(i -> i % 2 == 0).collect(Collectors.toList());
        System.out.println(newlist);

        List<Integer> newList1 = list1.stream().filter(i-> i >10).collect(Collectors.toList());
        System.out.println(newList1);
    }
}
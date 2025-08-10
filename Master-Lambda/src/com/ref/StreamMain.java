package com.ref;

import java.util.List;

public class StreamMain {
    public static void main(String[] args) {

      List<Integer> integers =  List.of(12, 256, 124, 14, 34);

        System.out.println(integers);

        integers.stream().forEach(e->{
            System.out.println(integers);

            integers.stream().forEach(System.out::println);

        });
    }
}

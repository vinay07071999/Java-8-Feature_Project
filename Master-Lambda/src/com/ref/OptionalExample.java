package com.ref;

import java.util.Optional;

public class OptionalExample
{
    String name;

    public static Optional<String> getName(){
        String name = "Vinay Kumar";
        return Optional.ofNullable(name);
    }

    public static void main(String[] args) {

        String str = null;
//        if (str==null)
//        {
//            System.out.println("This is null object");
//        }else {
//            System.out.println(str.length());
//        }

       Optional<String> optional = Optional.ofNullable(str);

        System.out.println(optional.isPresent());

        //System.out.println(optional.get());

        System.out.println(optional.orElse("No Value is this Object"));


        Optional<String> nameOptional = getName();
        System.out.println(nameOptional.orElse("null return"));
       }

}

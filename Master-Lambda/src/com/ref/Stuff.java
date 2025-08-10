package com.ref;

import java.time.LocalDate;

public class Stuff
{
    public static void doStuff(){
    System.out.println("i am going to market");
    System.out.println("I am going second time in market");
        LocalDate now = LocalDate.now();
        System.out.println(now.toString());
    }


    public static void threadTask(){

        for (int i=1; i<=10; i++) {
            System.out.println(i * 2);
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    public void printNumber()
    {

        for (int i=1; i<=10; i++) {
            System.out.println(i);
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }


}

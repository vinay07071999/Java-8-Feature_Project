package com.ref;

public class RefDemo
{
    public static void main(String[] args) {
        System.out.println("Learning Methods Reference.....");


        //provide the implementation of WorkInter

        //static method ko refer kiya hai
        //className::methodName
        WorkInter workInter = Stuff::doStuff;
        workInter.doTask();
        Runnable runnable= Stuff::threadTask;

        Thread d=new Thread(runnable);
        d.start();


        //referring non-static method
        //object::methodName
        Stuff ob=new Stuff();
        Runnable runnable1 = ob::printNumber;

        Thread d1 = new Thread(runnable1);
        d1.start();
    }
}

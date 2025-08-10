package Work;

public class Main
{
    public static void main(String[] args)
    {
        System.out.println("My System Starts.....");


       // MyInterface myInterface = new MyInterImpl() ;
        // myInterface.sayHello();


//        MyInterface i = new MyInterImpl(){
//            @Override
//            public void sayHello(){
//                System.out.println("This is first anonymous class");
//            }
//        };
//
//        i.sayHello();
//
//
//        MyInterface i2 = new MyInterface() {
//            @Override
//            public void sayHello() {
//                System.out.println("This is Second Anonymous Class");
//            }
//        };
//
//        i2.sayHello();


        //using our interface with the help of lambda

        MyInterface i = () -> System.out.println("This is first time i am using lambda ");
        i.sayHello();

        MyInterface i2 = () -> System.out.println("This is second time i am using lambda");

        i2.sayHello();

        SumInter sumInter = ( a, b) -> a + b;

        System.out.println(sumInter.sum(45, 78));
        System.out.println(sumInter.sum(12, 40));

        LengthInter lengthInter = str -> str.length();

        System.out.println("Length of the string is "+lengthInter.getLength("Er.Vinay Kumar Using Lambda"));
    }
}

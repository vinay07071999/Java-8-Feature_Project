package Work;

public class ThreadDemo {

    public static void main(String[] args) {

        //First thread: Thread  -  JOHN

        Runnable thread1=()->{

            //this is body of the thread
            //stuff
            for (int i = 1; i <= 15; i++) {
                System.out.println("Value of i is " + i);
                try {
                    Thread.sleep(1000); // Sleep for 1 second
                } catch (InterruptedException e) {
                    e.printStackTrace(); // Correct method name
                }
            }
        };

        Thread t23 = getThread(thread1);
        t23.start();
    }

    private static Thread getThread(Runnable thread1) {
        Thread t = new Thread(thread1);             // Pass it to a Thread
        t.setName("Vinay Kumar");                   // Set thread name
        t.start();

        Runnable t2 = () -> {

            try{

                for (int i=1; i<= 15; i++){
                    System.out.println(i*15);
                    Thread.sleep(2000);
                }

            }catch (InterruptedException e)
            {
                e.printStackTrace();
            }
        };

        Thread t23 = new Thread(t2);
        return t23;
    }
}

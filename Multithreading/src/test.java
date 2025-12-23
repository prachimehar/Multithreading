import java.sql.SQLOutput;

public class test {
    static void main(String[] args){

        Counter c = new Counter();
        MyThread t1 = new MyThread(c);
        MyThread t2 = new MyThread(c);

        t1.start();
        t2.start();

        try{
            t1.join();
            t2.join();
        } catch (Exception e) {
            System.out.println(e);
        }

        System.out.println(c.getCount());
        
//        world w = new world();
//
//        System.out.println(Thread.currentThread().getState()); // You are inside the main thread, And since it is running → state = RUNNABLE
//
//        System.out.println(Thread.currentThread().getName());
//
//        for(int i=0; i<1000; i++){
//            System.out.println("Hello");
//        }

    }

}

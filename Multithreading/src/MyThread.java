import java.sql.SQLOutput;

public class MyThread extends Thread{

    private Counter counter;

    public MyThread(Counter counter){
        this.counter = counter;
    }

    @Override
    public void run() {
        for(int i=0; i<1000; i++){
            counter.increment();
        }
    }

    //    @Override
//    public void run() {
//        System.out.println("RUNNING");
//        try {
//            Thread.sleep(2000);
//        } catch (InterruptedException e) {
//            System.out.println(e);
//        }
//    }

    static void main(String[] args){









//        MyThread t1 = new MyThread();
//        System.out.println(t1.getState()); // NEW
//        t1.start();
//        System.out.println(t1.getState()); // RUNNABLE
//        System.out.println(Thread.currentThread().getState()); // Basically its in running state but in java we dont specifically dont have running state its in RUNNABLE state
//        Thread.sleep(100);
//        System.out.println(t1.getState());
//        t1.join();
//        System.out.println(t1.getState());

    }
}

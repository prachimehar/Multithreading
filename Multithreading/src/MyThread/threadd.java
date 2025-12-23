package MyThread;

public class threadd extends Thread{

    @Override
    public void run() {
        try {
            Thread.sleep(1000);
            System.out.println("Thread is running..... ");
        } catch (InterruptedException e) {
            System.out.println("Thread interrupted: "+ e);
        }
    }

    static void main(String[] args) {
        threadd t1 = new threadd();
        t1.start();
        t1.interrupt();
    }
}

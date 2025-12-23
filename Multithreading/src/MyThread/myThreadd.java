package MyThread;

public class myThreadd extends Thread {
    @Override
    public void run() {
        while(true){
            System.out.println("Hello World");
        }
    }

    static void main(String[] args) {
        myThreadd t1 = new myThreadd();
        t1.setDaemon(true);
        t1.start();
        System.out.println("Main done");
    }
}

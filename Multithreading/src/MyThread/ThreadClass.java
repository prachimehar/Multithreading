package MyThread;

public class ThreadClass extends Thread{

    public ThreadClass(String name) {
        super(name);
    }

    @Override
    public void run() {
        System.out.println("Thread is running.......");
        for (int i=0; i<5; i++){
            StringBuilder sb = new StringBuilder();
            for(int j=0; j<100000000; j++){
                sb.append("a");
            }
            System.out.println(Thread.currentThread().getName() + " --> Priority: " + Thread.currentThread().getPriority() + " --> count: " + i);
            try {
                Thread.sleep(10);
            } catch (InterruptedException e) {
                System.out.println(e);
            }
        }
    }

    static void main(String[] args) {
        ThreadClass h = new ThreadClass("High");
        ThreadClass m = new ThreadClass("Medium");
        ThreadClass l = new ThreadClass("Low");

        h.setPriority(Thread.MAX_PRIORITY);
        m.setPriority(Thread.NORM_PRIORITY);
        l.setPriority(Thread.MIN_PRIORITY);

        h.start();
        m.start();
        l.start();
    }
}

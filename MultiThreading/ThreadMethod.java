public class ThreadMethod extends Thread {
    public void run(){
        for(int i = 0; i <= 5; i++) {
             System.out.println("Thread : "+i+" is running on "+Thread.currentThread().getName());
             Thread.yield(); // Yielding the thread to allow other threads to execute
            }

    }
    public static void main(String[] args) {
        Thread t1 = new Thread(new ThreadMethod());
        Thread t2 = new Thread(new ThreadMethod());
         t1.setName("T1");
         t2.setName("T2");
        t1.start();
        t2.start();
    }
}

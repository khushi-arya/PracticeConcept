public class Threapriority extends Thread {

    public void run() {
        try{
            Thread.sleep(3000);
            System.out.println("Thread is running with priority from try block : "+Thread.currentThread().getName());
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("Thread is running with priority from method block : "+Thread.currentThread().getName());
    }
    public static void main(String[] args) {
        for(int i = 0 ; i<10; i++){
        Thread t1 = new Thread(new Threapriority());
        Thread t2 = new Thread(new Threapriority());
         t1.setName("T1");
         t2.setName("T2");
        t1.setPriority(Thread.MAX_PRIORITY);
        t2.setPriority(Thread.MIN_PRIORITY);
        
         t1.start();
         t2.start();
        }

    }
}
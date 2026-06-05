public class NumberThread extends Thread {
    @Override
    public void run() {
        int i = 0;
        while (true) {
            i++;
            System.out.println("Number Thread: " + i + " " + Thread.currentThread().getName());
            Thread.yield(); // Yield to allow other threads to execute
        }
        }
    
    public static void main(String[] args) {
       
        NumberThread thread1 = new NumberThread();
        NumberThread thread2 = new NumberThread();

        thread1.setName("Thread-1");
        thread2.setName("Thread-2");

        thread1.setDaemon(true);
        //thread2.setDaemon(true);

        thread1.start();
        thread2.start();
    }
}

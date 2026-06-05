public class ThreadLifeCycle extends Thread {
    public void run(){
        System.out.println("Thread is running...");
    }
    public static void main(String[] args) throws InterruptedException {
        ThreadLifeCycle t1 = new ThreadLifeCycle();
        System.out.println(t1.getState()); /// Executed by main thread, so it is in NEW state
        t1.join(); // Wait for the thread to finish
        System.out.println(t1.getState());/// Executed by main thread, so it is in TERMINATED state
        t1.start();// Executed by  threadLifecycle thread (new thread ), so it is in RUNNABLE state
        System.out.println(t1.getState());/// Executed by main thread, so it is in Runnable state

        try {
            Thread.sleep(10000); // Sleep for a short time to allow the thread to finish
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println(t1.getState());/// Executed by main thread, so it is in TERMINATED state
        
        //Once a thread reaches TERMINATED, it stays there permanently.
    }
}

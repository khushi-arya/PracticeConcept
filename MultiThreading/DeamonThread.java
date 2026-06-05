public class DeamonThread extends Thread {
    public void run(){
        while (true) {
            System.out.println("Daemon thread is running...");
             
            
        }
    }
    public static void main(String[] args){
        DeamonThread t1 = new DeamonThread();
        
        t1.setDaemon(true);
        t1.start();
        System.out.println("Main thread is running...");
    }
}

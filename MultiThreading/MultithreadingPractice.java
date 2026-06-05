public class MultithreadingPractice extends Thread{
     public void run(){
        for(int i=0;i<100;i++){
            System.out.println("Thread is running 2");
        }
    }
    public static void main(String[] args) {
        MulitiOne t1 = new MulitiOne();
        MultithreadingPractice t2 = new MultithreadingPractice();
        MulitiTwo t3 = new MulitiTwo();
        Thread t4 = new Thread(t3);
        t4.start();
        t2.start();
        t1.start();

    }
}
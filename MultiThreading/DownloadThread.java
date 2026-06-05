public class DownloadThread extends Thread {

    public void run(){
       for(int i=1; i<100; i++){
           System.out.println("Donwloading file " + Thread.currentThread().getName() + " " + i + "%");
       }
    }
    public static void main(String[] args) {
        Thread t1 = new DownloadThread();
        Thread t2 = new DownloadThread(); 
        Thread t3 = new DownloadThread();
        t1.setName("Music");
        t2.setName("Video");
        t3.setName("Document");
        t1.start();
        t2.start();
        t3.start();  
    }
}

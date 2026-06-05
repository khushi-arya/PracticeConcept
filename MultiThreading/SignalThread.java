public class SignalThread extends Thread {
    public void run() {
        while (true) {
            try {
                System.out.println("Signal -> red : STOP");
                Thread.sleep(5000);

                System.out.println("Signal -> yellow : PREPARE TO STOP");
                Thread.sleep(5000);

                System.out.println("Signal -> green : GO");
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            } finally {
                System.out.println("Signal Thread is exiting.");
            }
        }
    }

    public static void main(String[] arg) {
       SignalThread signalThread = new SignalThread();
       //signalThread.setDaemon(true);
         signalThread.start();
    }
}

public class AThread extends Thread{

    private int counter = 10;
    private static int threadCounter = 0;
    private int threadNo = ++ threadCounter; //threadNo stands for thread number

    public AThread() {
        System.out.println("Created a thread with no:" + threadNo);
    }

    @Override
    public void run() {
        while (true) {
            System.out.println("Thread " + threadNo + "(" + counter + ")");

            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            counter--;

            if (counter == 0) {
                return;
            }
            }
    }
}

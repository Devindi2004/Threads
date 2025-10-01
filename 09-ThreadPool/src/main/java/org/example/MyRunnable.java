public class MyRunnable implements Runnable {
    private String Threadname;
    public MyRunnable(String Threadname) {
        this.Threadname = Threadname;
    }
    @Override
    public void run() {
        System.out.println( " Thread Started"+ Threadname );
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println( " Thread Finished"+ Threadname );
    }
}

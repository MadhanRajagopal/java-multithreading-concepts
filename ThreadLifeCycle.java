/*

Thread Life Cycle State
NEW  -->  RUNNABLE  -->  WAITING / TIMED WAITING  -->  TERMINATED

*/

public class ThreadLifeCycle extends Thread {

Object lock = new Object();

    public static void main(String[] args)  {

        // New State
        Thread t1 = new Thread( new ThreadLifeCycle());
        System.out.println(t1.getState());  //NEW

        // Runnable State
        t1.start();
        System.out.println(t1.getState());  //RUNNABLE


        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println(t1.getState()); // TIMED_WAITING

        // Wait until it finishes
        try {
            t1.join();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        System.out.println(t1.getState());   //TERMINATED
    }


    @Override
    public void run() {
        System.out.println("Thread executing a task");
        synchronized (lock){
            try {
                // Wait State with Time bounded wait state
                lock.wait(2000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }

    }

}

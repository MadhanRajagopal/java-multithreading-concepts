package deadlock;

public class DeadLockFixSolution1 {
    public static final Object RESOURCE_LOCK_1 = new Object();
    public static final Object RESOURCE_LOCK_2 = new Object();
        public static void main(String[] args) {
            Thread t1 = new Thread(()->{
                synchronized (RESOURCE_LOCK_1) {
                    System.out.println(String.format("%s :: Acquire lock on RESOURCE_LOCK_1", Thread.currentThread().getName()));
                    try {
                        Thread.sleep(1000);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                    System.out.println(String.format("%s :: Waiting for access RESOURCE_LOCK_2", Thread.currentThread().getName()));
                    synchronized (RESOURCE_LOCK_2) {

                        System.out.println(String.format("%s :: Acquired lock on RESOURCE_LOCK_2", Thread.currentThread().getName()));
                    }
                    try {
                        Thread.sleep(8000);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }

                }


            },"Thread-1");

            Thread t2 = new Thread(()->{
                synchronized (RESOURCE_LOCK_1) {
                    System.out.println(String.format("%s :: Acquired lock on RESOURCE_LOCK_1", Thread.currentThread().getName()));
                    try {
                        Thread.sleep(1000);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                    System.out.println(String.format("%s :: Waiting for access RESOURCE_LOCK_2", Thread.currentThread().getName()));
                    synchronized (RESOURCE_LOCK_2) {
                        System.out.println(String.format("%s :: Acquired lock on RESOURCE_LOCK_2", Thread.currentThread().getName()));
                    }

                }

            },"Thread-2");

            t1.start();
            t2.start();
        }

}

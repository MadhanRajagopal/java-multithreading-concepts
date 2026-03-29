package deadlock;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;

public class ReentrantLockExample {

    private static final ReentrantLock lock1 = new ReentrantLock();
    private static final ReentrantLock lock2 = new ReentrantLock();

    public static void main(String[] args) {

        Thread t1 = new Thread(() -> {
            boolean lock1Acquired = false;
            try {
                lock1Acquired = lock1.tryLock(1, TimeUnit.SECONDS);
                if (lock1Acquired) {
                    System.out.println(String.format("%s :: Acquired lock1", Thread.currentThread().getName()));

                    Thread.sleep(100);
                    System.out.println(String.format("%s :: Waiting for access lock 2", Thread.currentThread().getName()));

                    boolean lock2Acquired =  lock2.tryLock(1, TimeUnit.SECONDS);
                    if (lock2Acquired) {
                        try {
                            System.out.println(String.format("%s :: got lock 2",Thread.currentThread().getName()));
                        } finally {
                            if(lock2Acquired){
                                lock2.unlock();
                            }

                        }
                    } else {
                        System.out.println(String.format("%s :: could not get lock2",Thread.currentThread().getName()));
                    }
                } else {
                    System.out.println(String.format("%s :: could not get lock1",Thread.currentThread().getName()));
                }

            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            } finally {
                if(lock1Acquired){
                    lock1.unlock();
                }


            }

        }, "Thread-1");

        Thread t2 = new Thread(() -> {
            boolean lock2Acquired = false;
            try {
                lock2Acquired = lock2.tryLock(1, TimeUnit.SECONDS);
                if (lock2Acquired) {
                    System.out.println(String.format("%s :: Acquired lock2", Thread.currentThread().getName()));

                    Thread.sleep(100);
                    System.out.println(String.format("%s :: Waiting for access lock 1", Thread.currentThread().getName()));

                    boolean lock1Acquired =  lock1.tryLock(1, TimeUnit.SECONDS);

                    if (lock1Acquired) {
                        try {
                            System.out.println(String.format("%s :: got lock 1",Thread.currentThread().getName()));
                        } finally {
                            if(lock1Acquired){
                                lock1.unlock();
                            }

                        }
                    } else {
                        System.out.println(String.format("%s :: could not get lock1",Thread.currentThread().getName()));
                    }
                } else {
                    System.out.println(String.format("%s :: could not get lock2",Thread.currentThread().getName()));
                }

            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            } finally {
                if(lock2Acquired){
                    lock2.unlock();
                }

            }
        }, "Thread-2");

        t1.start();
        t2.start();
    }
}

/*

Starvation occurs when a thread waits indefinitely because other threads continuously acquire for lock it.

 t1 enters longRunningTask() and never releases the lock
 t2 wants the same lock (shortTask())
 t2 waits forever
 CPU is active, program is running
 But t2 is starving

 ------------------------------------------
+ Avoid long synchronized blocks
+ Use ExecutorService instead of manual threads
+ Use tryLock() with timeout


----------------------------------------------
 Lock lock = new ReentrantLock(true); → Fair Lock
 First-Come, First-Served (FIFO)
 Threads acquire the lock in the order they requested it

Pros
+ No starvation

Cons
+ Slightly slower
+ More context switching
----------------------------------------------
new ReentrantLock() → Unfair Lock
+ No guaranteed order
+ Causes starvation

Pros
+ Higher throughput
+ Better performance under heavy load

Cons
+ Starvation possible
+ Unpredictable execution order

 */

public class StarvationExample {

    public synchronized void longRunningTask() {
        while (true) {
            // Thread holds lock forever
        }
    }

    public synchronized void shortTask() {
        System.out.println(Thread.currentThread().getName()
                + " got chance to execute");
    }


    public static void main(String[] args) {
        StarvationExample obj = new StarvationExample();

        Thread t1 = new Thread(obj::longRunningTask, "High-Priority-Thread");
        Thread t2 = new Thread(obj::shortTask, "Low-Priority-Thread");

        t1.setPriority(Thread.MAX_PRIORITY);
        t2.setPriority(Thread.MIN_PRIORITY);

        t1.start();
        t2.start();
    }
}

package racecondition;


class Counter {
    private int counter;

    public void increment() {
        this.counter++;
    }

    public int getValue() {
        return this.counter;
    }

}

/* solution 1 using synchronized block
class Counter {
    private int counter;

    public void increment() {
        synchronized (this) {
            this.counter++;
        }
    }

    public int getValue() {
        return this.counter;
    }

} */


/* solution 2 using AtomicInteger Uses CAS (Compare-And-Swap), Lock-free and highly efficient for simple counters.

class Counter {
    private AtomicInteger count = new AtomicInteger();

    public void increment() {

        this.count.incrementAndGet();

    }

    public int getValue() {
        return this.count.get();
    }

}
*/


/* solution 3 using ReentrantLock -> Explicit locking gives more control


class Counter {
    private int count;
    private Lock lock = new ReentrantLock();

    public void increment() {
        lock.lock();
        try {
            this.count++;
        } finally {
            lock.unlock();
        }
    }

    public int getValue() {
        return this.count;
    }

}
*/

public class RaceConditionExample {
    public static void main(String[] args) throws InterruptedException {

        Counter counter = new Counter();

        Thread t1 = new Thread(()->{

           for( int i=0;i<1000;i++){
               counter.increment();
           }
        });

        Thread t2 = new Thread(()->{

            for( int i=0;i<1000;i++){
                counter.increment();
            }
        });

        t1.start();
        t2.start();

        t1.join();
        t2.join();
        System.out.println("Excepted value as 2000 and actual result :: "+counter.getValue());
    }
}

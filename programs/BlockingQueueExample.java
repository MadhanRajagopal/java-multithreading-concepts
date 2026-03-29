package programs;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

public class BlockingQueueExample {

    private final BlockingQueue<Integer> queue;


    public BlockingQueueExample(int limit) {
        this.queue = new ArrayBlockingQueue<>(limit);
    }


    public void producer() throws InterruptedException {
        int counter = 0;
        while (true) {
            counter++;
            System.out.println("Producer thread ::" + counter);
            queue.put(counter);
           Thread.sleep(1000);
        }
    }

    public void consumer() throws InterruptedException {
        while (true) {
            System.out.println("Consumer thread ::" + queue.take());
        }
    }


    public static void main(String[] args) {

        BlockingQueueExample obj = new BlockingQueueExample(5);
        Runnable producerTask = ()->{
            try {
                obj.producer();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

        };
        Runnable consumerTask = ()->{
            try {
                obj.consumer();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

        };

        new Thread(producerTask).start();
        new Thread(consumerTask).start();
    }
}

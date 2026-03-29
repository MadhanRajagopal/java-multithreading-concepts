package programs;

import java.util.LinkedList;
import java.util.Queue;

public class ProducerConsumerProblem {

    private final int limit;
    private final Queue<Integer> queue;


    public ProducerConsumerProblem(int limit) {
        this.limit = limit;
        this.queue = new LinkedList<>();
    }

    public void producer() throws InterruptedException {
        int counter = 0;
        while (true) {
            synchronized (this) {
                while (queue.size() == limit) {
                    this.wait();
                }
                counter++;
                System.out.println("Producer thread ::" + counter);
                queue.add(counter);
                this.notify();
                Thread.sleep(1000);
            }
        }
    }

    public void consumer() throws InterruptedException {
        while (true) {
            synchronized (this) {
                while (queue.isEmpty()) {
                    this.wait();
                }
                System.out.println("Consumer thread ::" + queue.poll());
                this.notify();
            }
        }
    }

    public static void main(String[] args) {

        ProducerConsumerProblem obj = new ProducerConsumerProblem(5);

        Runnable producerTask = () -> {
            try {
                for (int i = 0; i < 5; i++) {
                    obj.producer();
                }
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        };

        Runnable consumerTask = () -> {
            try {
                for (int i = 0; i < 5; i++) {
                    obj.consumer();
                }
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        };
        new Thread(producerTask).start();
        new Thread(consumerTask).start();
    }

}

package programs;

/*Print Numbers 1–10 Using 3 Threads in Sequence
Thread-1 : 1
Thread-2 : 2
Thread-3 : 3
Thread-1 : 4
Thread-2 : 5
Thread-3 : 6
 */
public class PrintNumbers {

    private int number = 1;

    public  void print(int threadId) throws InterruptedException {

        while(number <= 10) {

            synchronized(this) {

                while(number % 3 != threadId) {
                    this.wait();
                }

                System.out.println(String.format("%s :: %d",Thread.currentThread().getName(),number++));
                this.notifyAll();
            }
        }


    }


    public static void main(String[] args) {

        PrintNumbers obj =new PrintNumbers();

        new Thread(()-> {
            try {
                obj.print(1);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        },"Thread 1").start();
        new Thread(()-> {
            try {
                obj.print(2);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        },"Thread 2").start();
        new Thread(()-> {
            try {
                obj.print(0);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        },"Thread 3").start();
    }
}

package programs;

public class OddEvenPrint {

    private  int number=1;
    private final int limit ;

    public OddEvenPrint(int limit) {
        this.limit = limit;
    }


    public void print(int factor) throws InterruptedException {

            synchronized (this){
                while (true){

                    if(number==limit){
                        break;
                    }

                    if(number%2 !=factor){
                        this.wait();
                    }
                    System.out.println(String.format("%s :: %d",Thread.currentThread().getName(),number++));
                    this.notify();
                    Thread.sleep(1000);
            }
        }

    }

    public static void main(String[] args) {

        OddEvenPrint obj =new OddEvenPrint(5);

        new Thread(()-> {
            try {
                obj.print(1);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        },"Thread 1").start();
        new Thread(()-> {
            try {
                obj.print(0);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        },"Thread 2").start();

    }
}

import java.util.concurrent.Semaphore;

/*
Semaphore used to limit the number of threads that can access a shared resource at the same time.
*/
class ParkingLot {
    private int capacity;

    private Semaphore semaphore;

    public ParkingLot(int capacity) {
        this.capacity = capacity;
        this.semaphore = new Semaphore(capacity);
    }

    public void parkCar(String carName) throws InterruptedException {
        try {
            semaphore.acquire();
            Thread.sleep(400);
            System.out.println(carName + " has parked");
            Thread.sleep(500);
            System.out.println(carName + " has leaving");
        } finally {
            semaphore.release();
        }

    }
}

    public class SemaphoreExample {
        public static void main(String[] args) {
            ParkingLot parkingLot = new ParkingLot(2);

            for (int i = 1; i <= 5; i++) {
                String carName = "Car-" + i;
                Thread t1 = new Thread(() -> {
                    try {
                        System.out.println(carName + " is trying to park");
                        parkingLot.parkCar(carName);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                });
                t1.start();
            }
        }
    }





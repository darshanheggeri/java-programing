
class BusReservation {
    int seats = 1;

    void bookSeat(String name) {
        System.out.println(name + " is trying to book a seat");

        if (seats > 0) {
            System.out.println(name + " is checking seat availability");

            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                System.out.println(e);
            }

            seats--;
            System.out.println(name + " successfully booked the seat");
        } else {
            System.out.println(name + " failed to book the seat");
        }
    }

    synchronized void bookSeatSync(String name) {
        System.out.println(name + " is trying to book a seat");

        if (seats > 0) {
            System.out.println(name + " is checking seat availability");

            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                System.out.println(e);
            }

            seats--;
            System.out.println(name + " successfully booked the seat");
        } else {
            System.out.println(name + " failed to book the seat");
        }
    }
}

class BusReservationDemo {
    public static void main(String[] args) throws InterruptedException {

        System.out.println("Without Synchronization");

        BusReservation b1 = new BusReservation();

        Thread t1 = new Thread(() -> b1.bookSeat("Customer 1"));
        Thread t2 = new Thread(() -> b1.bookSeat("Customer 2"));

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("\nWith Synchronization");

        BusReservation b2 = new BusReservation();

        Thread t3 = new Thread(() -> b2.bookSeatSync("Customer 1"));
        Thread t4 = new Thread(() -> b2.bookSeatSync("Customer 2"));

        t3.start();
        t4.start();
    }
}

public class ServingCounter {
    private String[] dishes;
    private int capacity;
    private int count = 0;

    public ServingCounter(int capacity) {
        this.capacity = capacity;
        dishes = new String[capacity];
        System.out.println("Serving counter is ready with a max capacity of " + capacity + " for dishes.");
    }

    public synchronized void addDish(String chef, String dish) throws InterruptedException {
        while (count > capacity) {
            System.out.println("Chef" + chef + " is waiting for free space.");
            wait();
        }

        dishes[count] = dish;
        count++;

        notifyAll(); // Unblocks them from the wait state
    }

    public synchronized String takeDish(String waiter) throws InterruptedException {
        while (count <= 0) {
            System.out.println("Waiter" + waiter + " is waiting for a new dish.");
            wait();
        }

        String dish = dishes[count - 1];
        count--;

        notifyAll();
        System.out.println("Waiter " + waiter + " took a " + dish + " from the counter.");
        return dish;
    }

}

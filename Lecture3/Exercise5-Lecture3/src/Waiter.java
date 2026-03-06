public class Waiter implements Runnable{
    private String name;

    private ServingCounter servingCounter;

        public Waiter(String name, ServingCounter servingCounter) {
            this.name = name;
            this.servingCounter = servingCounter;
        }

        @Override
        public void run() {
            while (true) {

                try {
                    String dish = servingCounter.takeDish(name);
                    System.out.println("Serving the dish to the customer.");
                    Thread.sleep(1000);
                    System.out.println("Waiter " + name + " delivered the " + dish + " to the customer." ) ;
                } catch (InterruptedException e) {
                    System.out.println("Chef is going home...");
                }
            }

        }

    }

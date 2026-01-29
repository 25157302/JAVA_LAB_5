// This class implements the Motor interface
class WashingMachine implements Motor {

    // Implementing the run() method
    public void run() {
        System.out.println("Washing machine motor is running.");
    }

    // Implementing the consume() method
    public void consume() {
        System.out.println("Motor is consuming electricity.");
    }

    public static void main(String[] args) {

        // Creating object of WashingMachine
        WashingMachine wm = new WashingMachine();

        // Calling methods
        wm.run();
        wm.consume();

        // Accessing interface data member using object
        System.out.println("Capacity of the motor is: " + Motor.capacity);
    }
}

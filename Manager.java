// Manager uses the interface but does not implement bonus()
abstract class Manager implements Employee {

    double basic;

    // Constructor to receive basic salary
    Manager(double basic) {
        this.basic = basic;
    }

    // Implement earnings()
    public void earnings() {
        double da = 0.80 * basic;
        double hra = 0.15 * basic;
        double totalEarnings = basic + da + hra;

        System.out.println("Earnings - " + totalEarnings);
    }

    // Implement deductions()
    public void deductions() {
        double pf = 0.12 * basic;
        System.out.println("Deduction - " + pf);
    }

    // bonus() NOT implemented here
}

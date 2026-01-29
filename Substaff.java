import java.util.Scanner;

// Substaff extends Manager and implements bonus()
class Substaff extends Manager {

    // Constructor
    Substaff(double basic) {
        super(basic);
    }

    // Implement bonus()
    public void bonus() {
        double bonusAmount = 0.50 * basic;
        System.out.println("Bonus - " + bonusAmount);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Basic Salary: ");
        double basicSalary = sc.nextDouble();

        // Create Substaff object
        Substaff s = new Substaff(basicSalary);

        // Call methods
        s.earnings();
        s.deductions();
        s.bonus();
    }
}


public class FullTimeEmployee extends Employee {

    private double basicSalary;
    private double hraPercentage;
    private double otherAllowance;

    // Constructor
    public FullTimeEmployee(int employeeId,
                            String employeeName,
                            String department,
                            double basicSalary,
                            double hraPercentage,
                            double otherAllowance) {

        super(employeeId, employeeName, department);

        if (!Double.isFinite(basicSalary) || basicSalary < 0) {
            throw new IllegalArgumentException(
                    "Basic salary must be a finite non-negative value");
        }

        if (!Double.isFinite(hraPercentage)
                || hraPercentage < 0
                || hraPercentage > 100) {

            throw new IllegalArgumentException(
                    "HRA percentage must be between 0 and 100");
        }

        if (!Double.isFinite(otherAllowance)
                || otherAllowance < 0) {

            throw new IllegalArgumentException(
                    "Other allowance must be a finite non-negative value");
        }

        this.basicSalary = basicSalary;
        this.hraPercentage = hraPercentage;
        this.otherAllowance = otherAllowance;
    }

    // Getters
    public double getBasicSalary() {
        return basicSalary;
    }

    public double getHraPercentage() {
        return hraPercentage;
    }

    public double getOtherAllowance() {
        return otherAllowance;
    }

    // Calculate monthly pay
    @Override
    public double calculateMonthlyPay() {

        double hra = (basicSalary * hraPercentage) / 100;

        return basicSalary + hra + otherAllowance;
    }

    // Display full-time employee details
    @Override
    public void displayEmployeeDetails() {

        System.out.println("\nEmployee Type : Full-Time");

        super.displayEmployeeDetails();

        System.out.println("Basic Salary  : " + basicSalary);
        System.out.println("HRA Percentage: " + hraPercentage + "%");
        System.out.println("Other Allowance: " + otherAllowance);

        System.out.println("Monthly Pay   : "
                + calculateMonthlyPay());
    }
}




public class ContractEmployee extends Employee {

    private double dailyRate;
    private int payableDays;

    // Constructor
    public ContractEmployee(int employeeId,
                            String employeeName,
                            String department,
                            double dailyRate,
                            int payableDays) {

        super(employeeId, employeeName, department);

        if (!Double.isFinite(dailyRate) || dailyRate < 0) {
            throw new IllegalArgumentException(
                    "Daily rate must be a finite non-negative value");
        }

        if (payableDays < 0 || payableDays > 31) {
            throw new IllegalArgumentException(
                    "Payable days must be between 0 and 31");
        }

        this.dailyRate = dailyRate;
        this.payableDays = payableDays;
    }

    // Getters
    public double getDailyRate() {
        return dailyRate;
    }

    public int getPayableDays() {
        return payableDays;
    }

    // Calculate monthly pay
    @Override
    public double calculateMonthlyPay() {

        return dailyRate * payableDays;
    }

    // Display contract employee details
    @Override
    public void displayEmployeeDetails() {

        System.out.println("\nEmployee Type : Contract");

        super.displayEmployeeDetails();

        System.out.println("Daily Rate    : " + dailyRate);
        System.out.println("Payable Days  : " + payableDays);

        System.out.println("Monthly Pay   : "
                + calculateMonthlyPay());
    }
}



public abstract class Employee implements Payable {

    private int employeeId;
    private String employeeName;
    private String department;

    // Constructor
    public Employee(int employeeId,
                    String employeeName,
                    String department) {

        if (employeeId <= 0) {
            throw new IllegalArgumentException(
                    "Employee ID must be positive");
        }

        if (employeeName == null || employeeName.isBlank()) {
            throw new IllegalArgumentException(
                    "Employee name cannot be blank");
        }

        if (department == null || department.isBlank()) {
            throw new IllegalArgumentException(
                    "Department cannot be blank");
        }

        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.department = department;
    }

    // Getters
    public int getEmployeeId() {
        return employeeId;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public String getDepartment() {
        return department;
    }

    // Display common employee details
    public void displayEmployeeDetails() {

        System.out.println("Employee ID   : " + employeeId);
        System.out.println("Employee Name : " + employeeName);
        System.out.println("Department    : " + department);
    }

    // Abstract payroll method
    @Override
    public abstract double calculateMonthlyPay();

}



public abstract class Employee {

    private int employeeId;
    private String employeeName;
    private double salary;
    private Department department;

    public Employee(int employeeId, String employeeName,
                   double salary, Department department) {

        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.salary = salary;
        this.department = department;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public double getSalary() {
        return salary;
    }

    public Department getDepartment() {
        return department;
    }

   
    public abstract double calculateBonus();

    public void displayDetails() {
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Employee Name: " + employeeName);
        System.out.println("Salary: " + salary);
        System.out.println("Department: " +
                           department.getDepartmentName());
        System.out.println("Bonus: " + calculateBonus());
    }
}
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        EmployeeDAO dao = new EmployeeDAO();

        int choice;

        do {
            System.out.println("\n===== EMPLOYEE DEPARTMENT MANAGEMENT =====");
            System.out.println("1. Insert Developer");
            System.out.println("2. Insert Tester");
            System.out.println("3. Insert Manager");
            System.out.println("4. Display Employees Department-wise");
            System.out.println("5. Search Employee by ID");
            System.out.println("6. Display Employee with Department JOIN");
            System.out.println("7. Calculate Employee Bonuses");
            System.out.println("8. Exit");
            System.out.print("Enter Your Choice: ");

            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

                case 1:
                    insertEmployee(sc, dao, "Developer", 1);
                    break;

                case 2:
                    insertEmployee(sc, dao, "Tester", 2);
                    break;

                case 3:
                    insertEmployee(sc, dao, "Manager", 3);
                    break;

                case 4:
                    System.out.println("\nDepartments:");
                    System.out.println("1. Java Development");
                    System.out.println("2. Testing");
                    System.out.println("3. Management");

                    System.out.print("Enter Department ID: ");
                    int deptId = Integer.parseInt(sc.nextLine());

                    dao.displayEmployeesDepartmentWise(deptId);
                    break;

                case 5:
                    System.out.print("Enter Employee ID: ");
                    int searchId = Integer.parseInt(sc.nextLine());

                    dao.searchEmployee(searchId);
                    break;

                case 6:
                    dao.displayEmployeesWithDepartments();
                    break;

                case 7:
                    dao.displayBonuses();
                    break;

                case 8:
                    System.out.println("Exiting Employee Management...");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 8);

        sc.close();
    }

    public static void insertEmployee(Scanner sc, EmployeeDAO dao,
                                     String employeeType, int departmentId) {

        System.out.print("Enter Employee ID: ");
        int id = Integer.parseInt(sc.nextLine());

        System.out.print("Enter Employee Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Salary: ");
        double salary = Double.parseDouble(sc.nextLine());

        String departmentName;

        if (departmentId == 1) {
            departmentName = "Java Development";
        } else if (departmentId == 2) {
            departmentName = "Testing";
        } else {
            departmentName = "Management";
        }

        Department department = new Department(departmentId, departmentName);

        Employee employee;

        if (employeeType.equals("Developer")) {
            employee = new Developer(id, name, salary, department);
        } else if (employeeType.equals("Tester")) {
            employee = new Tester(id, name, salary, department);
        } else {
            employee = new Manager(id, name, salary, department);
        }

        dao.insertEmployee(employee, employeeType);

        System.out.println("\n===== EMPLOYEE DETAILS =====");
        employee.displayDetails();
    }
}
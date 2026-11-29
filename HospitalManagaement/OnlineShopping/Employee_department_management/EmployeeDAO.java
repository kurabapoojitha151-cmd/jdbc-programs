import java.sql.*;

public class EmployeeDAO {

    public void insertEmployee(Employee e, String employeeType) {

        String sql = "INSERT INTO employees VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, e.getEmployeeId());
            ps.setString(2, e.getEmployeeName());
            ps.setDouble(3, e.getSalary());
            ps.setInt(4, e.getDepartment().getDepartmentId());
            ps.setString(5, employeeType);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Employee Inserted Successfully!");
            }

        } catch (SQLException ex) {
            System.out.println("Insert Error: " + ex.getMessage());
        }
    }
    public void displayEmployeesDepartmentWise(int departmentId) {

        String sql = "SELECT * FROM employees WHERE departmentId = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, departmentId);

            try (ResultSet rs = ps.executeQuery()) {

                System.out.println("\n===== DEPARTMENT EMPLOYEES =====");

                while (rs.next()) {

                    System.out.println("Employee ID: " +
                                       rs.getInt("employeeId"));
                    System.out.println("Name: " +
                                       rs.getString("employeeName"));
                    System.out.println("Salary: " +
                                       rs.getDouble("salary"));
                    System.out.println("Type: " +
                                       rs.getString("employeeType"));

                    System.out.println("-------------------------");
                }
            }

        } catch (SQLException ex) {
            System.out.println("Department Display Error: " +
                               ex.getMessage());
        }
    }

    public void searchEmployee(int employeeId) {

        String sql = "SELECT e.*, d.departmentName " +
                     "FROM employees e " +
                     "JOIN departments d " +
                     "ON e.departmentId = d.departmentId " +
                     "WHERE e.employeeId = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, employeeId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    System.out.println("\n===== EMPLOYEE FOUND =====");
                    System.out.println("Employee ID: " +
                                       rs.getInt("employeeId"));
                    System.out.println("Name: " +
                                       rs.getString("employeeName"));
                    System.out.println("Salary: " +
                                       rs.getDouble("salary"));
                    System.out.println("Department: " +
                                       rs.getString("departmentName"));
                    System.out.println("Type: " +
                                       rs.getString("employeeType"));

                } else {
                    System.out.println("Employee Not Found!");
                }
            }

        } catch (SQLException ex) {
            System.out.println("Search Error: " + ex.getMessage());
        }
    }
    public void displayEmployeesWithDepartments() {

        String sql = "SELECT e.employeeId, e.employeeName, " +
                     "d.departmentName, e.salary, e.employeeType " +
                     "FROM employees e " +
                     "JOIN departments d " +
                     "ON e.departmentId = d.departmentId";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n===== EMPLOYEE DEPARTMENT DETAILS =====");

            while (rs.next()) {

                System.out.println("Employee ID: " +
                                   rs.getInt("employeeId"));
                System.out.println("Employee Name: " +
                                   rs.getString("employeeName"));
                System.out.println("Department Name: " +
                                   rs.getString("departmentName"));
                System.out.println("Salary: " +
                                   rs.getDouble("salary"));
                System.out.println("Employee Type: " +
                                   rs.getString("employeeType"));

                System.out.println("-------------------------");
            }

        } catch (SQLException ex) {
            System.out.println("JOIN Error: " + ex.getMessage());
        }
    }

    public void displayBonuses() {

        String sql = "SELECT e.*, d.departmentName " +
                     "FROM employees e " +
                     "JOIN departments d " +
                     "ON e.departmentId = d.departmentId";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n===== EMPLOYEE BONUS DETAILS =====");

            while (rs.next()) {

                int id = rs.getInt("employeeId");
                String name = rs.getString("employeeName");
                double salary = rs.getDouble("salary");
                int departmentId = rs.getInt("departmentId");
                String departmentName = rs.getString("departmentName");
                String type = rs.getString("employeeType");

                Department department = new Department(
                    departmentId, departmentName
                );

                Employee employee;

                if (type.equalsIgnoreCase("Developer")) {
                    employee = new Developer(
                        id, name, salary, department
                    );
                } else if (type.equalsIgnoreCase("Tester")) {
                    employee = new Tester(
                        id, name, salary, department
                    );
                } else {
                    employee = new Manager(
                        id, name, salary, department
                    );
                }

                System.out.println("Employee Name: " +
                                   employee.getEmployeeName());
                System.out.println("Employee Type: " + type);
                System.out.println("Salary: " + employee.getSalary());
                System.out.println("Bonus: " +
                                   employee.calculateBonus());

                System.out.println("-------------------------");
            }

        } catch (SQLException ex) {
            System.out.println("Bonus Error: " + ex.getMessage());
        }
    }
}
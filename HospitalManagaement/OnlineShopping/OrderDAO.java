import java.sql.*;

public class OrderDAO {

    public void insertCustomer(Customer c) {

        String sql = "INSERT INTO customers VALUES (?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, c.getcustomerId());
            ps.setString(2, c.getcustomerName());
            ps.setString(3, c.getemail());

            ps.executeUpdate();

            System.out.println("Customer Inserted Successfully!");

        } catch (SQLException e) {
            System.out.println("Customer Error: " + e.getMessage());
        }
    }

    public void insertProduct(Product p) {

        String sql = "INSERT INTO products VALUES (?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, p.getproductId());
            ps.setString(2, p.getproductName());
            ps.setDouble(3, p.getprice());

            ps.executeUpdate();

            System.out.println("Product Inserted Successfully!");

        } catch (SQLException e) {
            System.out.println("Product Error: " + e.getMessage());
        }
    }

    public void createOrder(Order o) {

        String sql = "INSERT INTO orders VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, o.getOrderId());
            ps.setInt(2, o.getCustomer().getcustomerId());
            ps.setInt(3, o.getProduct().getproductId());
            ps.setInt(4, o.getQuantity());
            ps.setDouble(5, o.getTotalAmount());

            ps.executeUpdate();

            System.out.println("Order Placed Successfully!");
            o.displayOrder();

        } catch (SQLException e) {
            System.out.println("Order Error: " + e.getMessage());
        }
    }


    public void displayOrders() {

        String sql = "SELECT o.orderId, c.customerName, " +
                     "p.productName, o.quantity, o.totalAmount " +
                     "FROM orders o " +
                     "JOIN customers c ON o.customerId = c.customerId " +
                     "JOIN products p ON o.productId = p.productId";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n===== ORDER DETAILS =====");

            while (rs.next()) {

                System.out.println("Order ID: " + rs.getInt("orderId"));
                System.out.println("Customer Name: " +
                                   rs.getString("customerName"));
                System.out.println("Product Name: " +
                                   rs.getString("productName"));
                System.out.println("Quantity: " + rs.getInt("quantity"));
                System.out.println("Total Amount: " +
                                   rs.getDouble("totalAmount"));

                System.out.println("-------------------------");
            }

        } catch (SQLException e) {
            System.out.println("Display Orders Error: " + e.getMessage());
        }
    }
}
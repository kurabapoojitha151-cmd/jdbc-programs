import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        OrderDAO dao = new OrderDAO();

        int choice;

        do {

            System.out.println("\n===== ONLINE SHOPPING ORDER MANAGEMENT =====");
            System.out.println("1. Insert Customer");
            System.out.println("2. Insert Product");
            System.out.println("3. Create Order");
            System.out.println("4. Display All Orders");
            System.out.println("5. Exit");
            System.out.print("Enter Your Choice: ");

            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

                case 1:

                    System.out.print("Enter Customer ID: ");
                    int cid = Integer.parseInt(sc.nextLine());

                    System.out.print("Enter Customer Name: ");
                    String cname = sc.nextLine();

                    System.out.print("Enter Email: ");
                    String email = sc.nextLine();

                    Customer c = new Customer(cid, cname, email);

                    dao.insertCustomer(c);
                    break;

                case 2:

                    System.out.print("Enter Product ID: ");
                    int pid = Integer.parseInt(sc.nextLine());

                    System.out.print("Enter Product Name: ");
                    String pname = sc.nextLine();

                    System.out.print("Enter Product Price: ");
                    double price = Double.parseDouble(sc.nextLine());

                    Product p = new Product(pid, pname, price);

                    dao.insertProduct(p);
                    break;

                case 3:

                    System.out.print("Enter Order ID: ");
                    int oid = Integer.parseInt(sc.nextLine());

                    System.out.print("Enter Customer ID: ");
                    int customerId = Integer.parseInt(sc.nextLine());

                    System.out.print("Enter Customer Name: ");
                    String customerName = sc.nextLine();

                    System.out.print("Enter Customer Email: ");
                    String customerEmail = sc.nextLine();

                    Customer orderCustomer = new Customer(
                        customerId, customerName, customerEmail
                    );

                    System.out.print("Enter Product ID: ");
                    int productId = Integer.parseInt(sc.nextLine());

                    System.out.print("Enter Product Name: ");
                    String productName = sc.nextLine();

                    System.out.print("Enter Product Price: ");
                    double productPrice = Double.parseDouble(sc.nextLine());

                    Product orderProduct = new Product(
                        productId, productName, productPrice
                    );

                    System.out.print("Enter Quantity: ");
                    int quantity = Integer.parseInt(sc.nextLine());

                    Order order = new Order(
                        oid, orderCustomer, orderProduct, quantity
                    );

                    dao.createOrder(order);
                    break;

                case 4:
                    dao.displayOrders();
                    break;

                case 5:
                    System.out.println("Exiting Shopping System...");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 5);

        sc.close();
    }
}
public class Order {

    private int orderId;
    private Customer customer;
    private Product product;
    private int quantity;
    private double totalAmount;

    public Order(int orderId, Customer customer,
                 Product product, int quantity) {

        this.orderId = orderId;
        this.customer = customer;
        this.product = product;
        this.quantity = quantity;

        this.totalAmount = product.getprice() * quantity;
    }

    public int getOrderId() {
        return orderId;
    }

    public Customer getCustomer() {
        return customer;
    }

    public Product getProduct() {
        return product;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getTotalAmount() {
        return totalAmount;
    }
    public void setQuantity(int quantity) {
        this.quantity = quantity;
        this.totalAmount = product.getprice() * quantity;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public void setProduct(Product product) {
        this.product = product;
        this.totalAmount = product.getprice() * quantity;
    }
    public void displayOrder() {

        System.out.println("Order ID: " + orderId);
        System.out.println("Customer: " + customer.getcustomerName());
        System.out.println("Product: " + product.getproductName());
        System.out.println("Quantity: " + quantity);
        System.out.println("Total Amount: " + totalAmount);
    }
}
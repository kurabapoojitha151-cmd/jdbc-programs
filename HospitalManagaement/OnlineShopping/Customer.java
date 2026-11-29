public class Customer{
    private int customerId;
    private String customerName;
    private String email;
    public Customer(int customerId,String customerName,String email){
        this.customerId=customerId;
        this.customerName=customerName;
        this.email=email;
    
    }
    public int getcustomerId(){
        return customerId;
    }
    public String getcustomerName()
    {
        return customerName;
    }
    public String getemail()
    {
        return email;
    }
    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public void setEmail(String email) {
        this.email = email;
    } 
}
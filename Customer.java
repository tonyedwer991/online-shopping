abstract public class Customer {

    private int customerID;
    private String customerName;
    private double balance;        // removed static

    public Customer(int customerID, String customerName, double balance) {
        this.customerID   = customerID;
        this.customerName = customerName;
        this.balance      = balance;   // removed static
    }

    public Customer() {
    }

    public int getCustomerID() {
        return customerID;
    }

    public void setCustomerID(int customerID) {
        this.customerID = customerID;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public double getBalance() {       // removed static
        return balance;
    }

    public void setBalance(double balance) {   // removed static, int → double
        this.balance = balance;
    }

    public void addBalance(double amount) {    // int → double
        if (amount > 0) {
            this.balance += amount;
        } else {
            System.out.println("Amount must be greater than zero.");
        }
    }

    public void displaycustomerinfo() {
        System.out.println("------------------------------------------------");
        System.out.println("  Customer ID   : " + customerID);
        System.out.println("  Customer Name : " + customerName);
        System.out.printf ("  Balance       : $%.2f%n", balance);
        System.out.println("------------------------------------------------");
    }

    abstract public double calculateDiscount();
}
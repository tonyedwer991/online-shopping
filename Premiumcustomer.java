public class Premiumcustomer extends  Customer {
    public Premiumcustomer(int customerID, String customerName, int balance) {
        super(customerID, customerName, balance);
    }
    @Override
    public double calculateDiscount() {
        return 0.3;
    }
}

public class Regualrcustomer extends Customer {
    public Regualrcustomer(int customerID, String customerName, int balance) {
        super(customerID, customerName, balance);
    }
    @Override
    public double calculateDiscount() {
        return 0.15;    }
}

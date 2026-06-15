import java.util.ArrayList;

public class Order {

    private String orderId;
    private String customerId;
    private ArrayList<Product> orderedItems;
    private double totalPrice;
    private boolean orderPlaced;

    public Order(String orderId, String customerId) {
        this.orderId      = orderId;
        this.customerId   = customerId;
        this.orderedItems = new ArrayList<Product>();
        this.totalPrice   = 0.0;
        this.orderPlaced  = false;
    }

    public void createOrder(Cart cart) {

        // 1. Check if cart is empty
        if (cart.getCartItems().isEmpty()) {
            System.out.println("================================================");
            System.out.println("  ❌ Cannot create order. Your cart is empty!   ");
            System.out.println("================================================");
            return;
        }

        // 2. Copy items from cart into order
        for (Product product : cart.getCartItems()) {
            orderedItems.add(product);
        }

        // 3. Calculate total
        for (Product product : orderedItems) {
            totalPrice += product.getPrice();
        }

        // 4. Place order and clear cart
        orderPlaced = true;
        cart.getCartItems().clear();

        System.out.println("================================================");
        System.out.println("   ✔ Order Placed Successfully!                  ");
        System.out.println("   Order ID   : " + orderId);
        System.out.println("   Customer ID: " + customerId);
        System.out.println("   Items      : " + orderedItems.size());
        System.out.printf ("   Total Price: $%.2f%n", totalPrice);
        System.out.println("================================================");
    }

    public void displayInvoice() {

        if (!orderPlaced) {
            System.out.println("================================================");
            System.out.println("  ❌ No order has been placed yet.              ");
            System.out.println("================================================");
            return;
        }

        System.out.println();
        System.out.println("================================================");
        System.out.println("                   INVOICE                      ");
        System.out.println("================================================");
        System.out.println("  Order ID    : " + orderId);
        System.out.println("  Customer ID : " + customerId);
        System.out.println("  Items Bought: " + orderedItems.size());
        System.out.println("------------------------------------------------");
        System.out.printf ("  %-5s %-20s %10s%n", "No.", "Product Name", "Price");
        System.out.println("------------------------------------------------");

        int count = 1;
        for (Product product : orderedItems) {
            System.out.printf("  %-5d %-20s $%9.2f%n",
                    count++, product.getProductName(), product.getPrice());
        }

        System.out.println("------------------------------------------------");
        System.out.printf ("  %-26s $%9.2f%n", "TOTAL PAID", totalPrice);
        System.out.println("================================================");
        System.out.println("       Thank you for shopping with us!          ");
        System.out.println("================================================");
        System.out.println();
    }

    // Getters
    public String getOrderId()                  { return orderId; }
    public String getCustomerId()               { return customerId; }
    public ArrayList<Product> getOrderedItems() { return orderedItems; }
    public double getTotalPrice()               { return totalPrice; }
    public boolean isOrderPlaced()              { return orderPlaced; }
}
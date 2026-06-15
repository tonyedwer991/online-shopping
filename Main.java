import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        ArrayList<Product> products = new ArrayList<Product>();
        Cart cart                   = new Cart();
        Order order                 = new Order("ORD-001", "1");
        Customer customer           = new Premiumcustomer(1, "Sam", 3000);
        Scanner input               = new Scanner(System.in);
        int choice;

        do {
            System.out.println();
            System.out.println("===== Shopping System =====");
            System.out.println("1. Add Product");
            System.out.println("2. Display Products");
            System.out.println("3. Add Product To Cart");
            System.out.println("4. View Cart");
            System.out.println("5. Purchase");
            System.out.println("6. Add Balance");
            System.out.println("7. View Customer Info");
            System.out.println("8. Exit");
            System.out.print("Enter Your Choice: ");
            choice = input.nextInt();
            input.nextLine();
            System.out.println();

            switch (choice) {

                case 1:
                    System.out.print("Enter Product Name : ");
                    String pname = input.nextLine();
                    System.out.print("Enter Price        : ");
                    double price = input.nextDouble();
                    System.out.print("Enter Quantity     : ");
                    int qty = input.nextInt();
                    System.out.print("Enter Product ID   : ");
                    int pid = input.nextInt();
                    input.nextLine();
                    Product newProduct = new Product(pname, price, qty, pid);
                    products.add(newProduct);
                    System.out.println("------------------------------------------------");
                    System.out.println("  ✔ Product \"" + pname + "\" added successfully.");
                    System.out.println("------------------------------------------------");
                    break;

                case 2:
                    if (products.isEmpty()) {
                        System.out.println("------------------------------------------------");
                        System.out.println("  No products available.");
                        System.out.println("------------------------------------------------");
                    } else {
                        System.out.println("------------------------------------------------");
                        System.out.println("             PRODUCT LIST                       ");
                        System.out.println("------------------------------------------------");
                        for (Product p : products) {
                            p.displayProduct();
                            System.out.println("------------------------------------------------");
                        }
                    }
                    break;

                case 3:
                    if (products.isEmpty()) {
                        System.out.println("  No products available to add.");
                        break;
                    }
                    System.out.print("Enter Product Name to Add to Cart: ");
                    String addName = input.nextLine();
                    boolean addFound = false;
                    for (Product p : products) {
                        if (p.getProductName().equalsIgnoreCase(addName)) {
                            cart.addtocart(p);
                            addFound = true;
                            break;
                        }
                    }
                    if (!addFound) {
                        System.out.println("  Product \"" + addName + "\" not found.");
                    }
                    break;

                case 4:
                    cart.displaycart();
                    break;

                case 5:
                    order.createOrder(cart);
                    order.displayInvoice();
                    break;

                case 6:
                    System.out.print("Enter Amount to Add: $");
                    double amount = input.nextDouble();
                    input.nextLine();
                    customer.addBalance(amount);
                    System.out.println("------------------------------------------------");
                    System.out.printf("  ✔ $%.2f added. New Balance: $%.2f%n",
                            amount, customer.getBalance());
                    System.out.println("------------------------------------------------");
                    break;

                case 7:
                    customer.displaycustomerinfo();
                    break;

                case 8:
                    System.out.println("================================================");
                    System.out.println("   Thank you for shopping with us. Goodbye!     ");
                    System.out.println("================================================");
                    break;

                default:
                    System.out.println("  Invalid choice. Please enter 1 to 8.");
            }

        } while (choice != 8);

        input.close();
    }
}
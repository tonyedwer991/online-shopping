import java.util.ArrayList;
public class Cart {

    private ArrayList<Product> cartItems = new ArrayList<Product>();
    public void addtocart(Product product) {
        cartItems.add(product);
        System.out.println("Added product to cart");
    }
     public void displaycart() {
        for (Product product : cartItems) {
            System.out.println("----------------");
            product.displayProduct();
        }
     }
     public void Removefromcart(String removeproductname) {
        boolean found = false;
        for (Product product : cartItems) {
            if (removeproductname.equalsIgnoreCase(product.getProductName())) {
                product.Removefromcart();
                found = true;
                break;
            }
        }

     }
     public void viewcart() {
        boolean cartfound = false;
        for (Product product : cartItems) {
            product.displayProduct();
            cartfound = true;
            break;
        }
     }
     public void calculateTotal() {
        int total = 0;
        for (Product product : cartItems) {
            total += product.getPrice();
            System.out.println("Total price is " + total);
            break;
        }

     }

    public ArrayList<Product> getCartItems() {
        return cartItems;
    }
}
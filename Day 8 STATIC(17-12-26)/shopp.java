class Customer {
    // Static variable: total products added by ALL customers (shared)
    static int totalProducts = 0;

    // Instance variables: each customer has their own
    String name;
    int cartCount;

    // Constructor: new customer starts with an empty cart
    Customer(String name) {
        this.name = name;
        this.cartCount = 0;
    }

    // Instance method: add products to THIS customer's cart
    void addProducts(int count) {
        cartCount += count;       // this customer's cart increases
        totalProducts += count;   // overall count increases too
    }

    // Instance method: show one customer's cart
    void displayCart() {
        System.out.println("Customer     : " + name);
        System.out.println("Cart Products: " + cartCount);
        System.out.println("-----------------------------");
    }

    // Static method: no customer object needed
    static void displayTotalProducts() {
        System.out.println("Total products added by all customers: " + totalProducts);
    }
}

public class shopp {
    public static void main(String[] args) {
        Customer c1 = new Customer("Aarthi");
        Customer c2 = new Customer("Kumar");
        Customer c3 = new Customer("Priya");

        c1.addProducts(3);
        c2.addProducts(5);
        c3.addProducts(2);
        c1.addProducts(4);   // Aarthi adds more later

        c1.displayCart();
        c2.displayCart();
        c3.displayCart();

        Customer.displayTotalProducts();
    }
}
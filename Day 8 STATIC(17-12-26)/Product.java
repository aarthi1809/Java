class Product {
    static double taxPercent;          // common tax for all products

    // Static block: initialized to 18% when the class is first loaded
    static {
        taxPercent = 18.0;
    }

    int productId;
    String name;
    double price;

    Product(int productId, String name, double price) {
        this.productId = productId;
        this.name = name;
        this.price = price;
    }

    // Static: revise the common tax
    static void setTaxPercent(double newTax) {
        taxPercent = newTax;
    }

    // Static: final price for ANY price, no product object needed
    static double calculateFinalPrice(double price) {
        return price + (price * taxPercent / 100);
    }

    void display() {
        System.out.println("ID: " + productId + " | " + name
                + " | Price: " + price
                + " | Tax: " + taxPercent + "%"
                + " | Final: " + calculateFinalPrice(price));
    }
}

public class Product {
    public static void main(String[] args) {
        Product p1 = new Product(1, "Laptop", 50000);
        Product p2 = new Product(2, "Mouse", 500);
        Product p3 = new Product(3, "Keyboard", 1500);

        System.out.println("===== Tax 18% =====");
        p1.display();
        p2.display();
        p3.display();

        Product.setTaxPercent(12.0);

        System.out.println("===== After revising tax to 12% =====");
        p1.display();
        p2.display();
        p3.display();

        System.out.println("Final price for 1000 (no object): "
                + Product.calculateFinalPrice(1000));
    }
}
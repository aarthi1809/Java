// Level 1: base class
class Product {
    int id;
    String name;
    double price;

    Product(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    // Product's contribution: the base price, with no tax or discount yet.
    double finalPrice() {
        return price;
    }
}

// Level 2: child of Product
class ElectronicProduct extends Product {
    int warrantyMonths;
    String brand;

    ElectronicProduct(int id, String name, double price,
                      int warrantyMonths, String brand) {
        super(id, name, price);
        this.warrantyMonths = warrantyMonths;
        this.brand = brand;
    }

    // ElectronicProduct's contribution: adds 18% GST on top of the base price.
    double finalPrice() {
        double basePrice = super.finalPrice();   // price from Product
        return basePrice + basePrice * 0.18;     // price + 18% GST
    }
}

// Level 3: child of ElectronicProduct
class Smartphone extends ElectronicProduct {
    int ram;            // in GB
    int storage;        // in GB
    int battery;        // in mAh
    double exchangeDiscount;

    Smartphone(int id, String name, double price,
               int warrantyMonths, String brand,
               int ram, int storage, int battery,
               double exchangeDiscount) {
        super(id, name, price, warrantyMonths, brand);
        this.ram = ram;
        this.storage = storage;
        this.battery = battery;
        this.exchangeDiscount = exchangeDiscount;
    }

    // Smartphone's contribution: subtracts a flat exchange discount
    // from the GST-inclusive price calculated by ElectronicProduct.
    double finalPrice() {
        double priceWithGst = super.finalPrice();   // price + GST
        return priceWithGst - exchangeDiscount;     // minus flat discount
    }
}

public class Main {
    public static void main(String[] args) {
        Smartphone s = new Smartphone(
            101, "Galaxy X", 20000,
            12, "Samsung",
            8, 128, 5000,
            2000
        );

        System.out.println("Product : " + s.name + " (" + s.brand + ")");
        System.out.println("Specs   : " + s.ram + "GB RAM, " + s.storage
                           + "GB storage, " + s.battery + "mAh");
        System.out.println("Final Price: Rs. " + s.finalPrice());
    }
}
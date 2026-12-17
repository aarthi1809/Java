class Consumer {
    // Static variable: one common price per unit, shared by all consumers
    static double pricePerUnit = 5.50;

    // Instance variables: each consumer has their own
    int consumerNumber;
    int unitsConsumed;

    // Constructor
    Consumer(int consumerNumber, int unitsConsumed) {
        this.consumerNumber = consumerNumber;
        this.unitsConsumed = unitsConsumed;
    }

    // Static method: revise the common price
    static void setPricePerUnit(double newPrice) {
        pricePerUnit = newPrice;
    }

    // Static method: bill for ANY number of units, no consumer object needed
    static double calculateBill(int units) {
        return units * pricePerUnit;
    }

    // Instance method: show one consumer's details and bill
    void display() {
        System.out.println("Consumer No    : " + consumerNumber);
        System.out.println("Units Consumed : " + unitsConsumed);
        System.out.println("Price per Unit : Rs." + pricePerUnit);
        System.out.println("Bill Amount    : Rs." + calculateBill(unitsConsumed));
        System.out.println("-----------------------------");
    }
}

public class Elebill {
    public static void main(String[] args) {
        Consumer c1 = new Consumer(501, 100);
        Consumer c2 = new Consumer(502, 250);
        Consumer c3 = new Consumer(503, 400);

        System.out.println("===== Price per unit: Rs.5.50 =====");
        c1.display();
        c2.display();
        c3.display();

        // Revise the price ONCE, using the class name
        Consumer.setPricePerUnit(7.00);

        System.out.println("===== After revising price to Rs.7.00 =====");
        c1.display();
        c2.display();
        c3.display();

        // Bill for any units without creating a consumer object
        System.out.println("Bill for 150 units (no object): Rs."
                + Consumer.calculateBill(150));
    }
}
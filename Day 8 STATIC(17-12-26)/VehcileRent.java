class Vehicle {
    static int totalVehicles = 0;      // shared count

    String regNo;                      // each vehicle's own
    String type;

    Vehicle(String regNo, String type) {
        this.regNo = regNo;
        this.type = type;
        totalVehicles++;               // auto update on registration
    }

    // Static: compares two vehicles, no particular vehicle object needed
    static boolean isSameCategory(Vehicle v1, Vehicle v2) {
        return v1.type.equals(v2.type);
    }

    static int getTotalVehicles() {
        return totalVehicles;
    }

    void display() {
        System.out.println("Reg No: " + regNo + " | Type: " + type);
    }
}

public class VehcileRent {
    public static void main(String[] args) {
        Vehicle v1 = new Vehicle("TN37AB1001", "Car");
        Vehicle v2 = new Vehicle("TN37CD2002", "Bike");
        Vehicle v3 = new Vehicle("TN38EF3003", "Car");

        v1.display();
        v2.display();
        v3.display();

        System.out.println("Total vehicles: " + Vehicle.getTotalVehicles());
        System.out.println("v1 and v2 same category? " + Vehicle.isSameCategory(v1, v2));
        System.out.println("v1 and v3 same category? " + Vehicle.isSameCategory(v1, v3));
    }
}
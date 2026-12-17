class Employee {
    // Static variables: shared by all employees
    static int nextId = 1001;
    static int totalEmployees = 0;

    // Instance variables: each employee has their own
    int empId;
    String name;
    double salary;

    // Constructor: ID is generated automatically, so only name and salary are passed
    Employee(String name, double salary) {
        this.empId = nextId;      // 1. give this employee the current ID
        nextId++;                 // 2. move to the next ID
        totalEmployees++;         // 3. increase the count
        this.name = name;
        this.salary = salary;
    }

    // Static method: no employee object needed
    static void displayTotal() {
        System.out.println("Total employees: " + totalEmployees);
    }

    // Instance method: prints one employee's details
    void display() {
        System.out.println("Employee ID : " + empId);
        System.out.println("Name        : " + name);
        System.out.println("Salary      : " + salary);
    }
}

public class Employee1 {
    public static void main(String[] args) {
        Employee e1 = new Employee("Aarthi", 45000);
        Employee e2 = new Employee("Jaya", 52000);
        Employee e3 = new Employee("Priya", 38000);
        Employee e4 = new Employee("Ravi", 60000);
        Employee e5 = new Employee("Meena", 47500);

        e1.display();
        e2.display();
        e3.display();
        e4.display();
        e5.display();

        Employee.displayTotal();
    }
}
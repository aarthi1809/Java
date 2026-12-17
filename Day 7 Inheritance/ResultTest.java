class Person {
    String name;
    int age;

    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

class Student extends Person {
    int rollNo;
    String department;

    Student(String name, int age, int rollNo, String department) {
        super(name, age);              // Person sets name, age
        this.rollNo = rollNo;
        this.department = department;
    }

    void display() {
        super.display();               // Person's details first
        System.out.println("Roll Number: " + rollNo);
        System.out.println("Department: " + department);
    }
}

class GraduateStudent extends Student {
    double cgpa;
    String thesisTitle;

    GraduateStudent(String name, int age, int rollNo, String department,
                    double cgpa, String thesisTitle) {
        super(name, age, rollNo, department);   // Student sets its part (and Person's, via its own super)
        this.cgpa = cgpa;
        this.thesisTitle = thesisTitle;
    }

    String getResult() {
        if (cgpa >= 8.5) {
            return "Distinction";
        } else if (cgpa >= 7) {
            return "First Class";
        } else {
            return "Pass";
        }
    }

    void display() {
        super.display();               // Person + Student details first
        System.out.println("CGPA: " + cgpa);
        System.out.println("Thesis Title: " + thesisTitle);
        System.out.println("Result: " + getResult());
    }
}

class ResultTest {
    public static void main(String[] args) {
        GraduateStudent g1 = new GraduateStudent("Arun", 24, 101, "CSE",
                                                 9.1, "AI in Healthcare");
        GraduateStudent g2 = new GraduateStudent("Divya", 23, 102, "IT",
                                                 7.5, "IoT Smart Farming");
        GraduateStudent g3 = new GraduateStudent("Karthik", 25, 103, "ECE",
                                                 6.2, "Wireless Sensor Networks");

        System.out.println("--- Student 1 ---");
        g1.display();

        System.out.println("\n--- Student 2 ---");
        g2.display();

        System.out.println("\n--- Student 3 ---");
        g3.display();
    }
}
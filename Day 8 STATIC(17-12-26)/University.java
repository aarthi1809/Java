class Student {
    // Static variable: one shared copy for all students
    static int totalStudents = 0;

    // Instance variables: each student has their own
    int studentId;
    String name;

    // Constructor: runs every time a new Student object is created
    Student(int studentId, String name) {
        this.studentId = studentId;
        this.name = name;
        totalStudents++;          // count increases automatically
    }

    // Static method: can be called without creating an object
    static int getTotalStudents() {
        return totalStudents;
    }

    // Instance method: prints one student's details
    void display() {
        System.out.println("Student ID : " + studentId);
        System.out.println("Name       : " + name);
        System.out.println("Total registrations so far: " + totalStudents);
        System.out.println("-----------------------------");
    }
}

public class University {
    public static void main(String[] args) {
        // Total can be read before any object exists
        System.out.println("Before creating students: " + Student.getTotalStudents());
        System.out.println("-----------------------------");

        Student s1 = new Student(101, "Aarthi");
        s1.display();
        Student s2 = new Student(102, "Abi");
        s2.display();
        Student s3 = new Student(103, "Priya");
        s3.display();
        Student s4 = new Student(104, "Jaya");
        s4.display();

        System.out.println("Total registered students: " + Student.getTotalStudents());
    }
}
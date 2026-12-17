// Level 1: base class
class Institution implements AutoCloseable {
    String name;
    String location;

    Institution(String name, String location) {
        this.name = name;
        this.location = location;
        System.out.println("Institution built : " + name + ", " + location);
    }

    public void close() {
        System.out.println("Institution cleaned up : " + name);
    }
}

// Level 2: child of Institution
class College extends Institution {
    String university;
    int numDepartments;

    College(String name, String location, String university, int numDepartments) {
        super(name, location);   // parent is built first
        this.university = university;
        this.numDepartments = numDepartments;
        System.out.println("College built     : affiliated to " + university);
    }

    public void close() {
        System.out.println("College cleaned up : " + university);
        super.close();           // then clean up the parent part
    }
}

// Level 3: child of College
class Department extends College {
    String deptName;
    String hod;

    Department(String name, String location, String university,
               int numDepartments, String deptName, String hod) {
        super(name, location, university, numDepartments);
        this.deptName = deptName;
        this.hod = hod;
        System.out.println("Department built  : " + deptName + " (HOD: " + hod + ")");
    }

    public void close() {
        System.out.println("Department cleaned up : " + deptName);
        super.close();           // then clean up the parent part
    }
}

public class Main1 {
    public static void main(String[] args) {
        // try-with-resources calls close() automatically at the end of the block
        try (Department d = new Department(
                "ABC Engineering College", "Coimbatore",
                "Anna University", 8,
                "IT", "Dr. Kumar")) {

            System.out.println("--- Department object is in use ---");
        }
    }
}


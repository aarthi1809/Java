import java.util.*;

class FixedView10 {
    public static void main(String[] args) {

        String[] shifts = {"MORNING", "EVENING", "NIGHT"};

        List<String> roster = Arrays.asList(shifts);

        System.out.println("Original Roster: " + roster);

        Arrays.fill(shifts, "OPEN");

        System.out.println("Updated Roster: " + roster);

        roster.set(0, "MORNING");

        System.out.println("After Set: " + roster);
    }
    
}
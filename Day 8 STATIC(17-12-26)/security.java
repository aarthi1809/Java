class User {
    static int maxAttempts;            // common limit for all users

    // Static block: security policy loaded before any user operation
    static {
        maxAttempts = 3;
        System.out.println("Security policy loaded. Max attempts = " + maxAttempts);
        System.out.println("-----------------------------");
    }

    String username;
    String password;
    int attempts;                      // each user's own count
    boolean locked;

    User(String username, String password) {
        this.username = username;
        this.password = password;
        this.attempts = 0;
        this.locked = false;
    }

    // Static: check whether a user is eligible for another attempt
    static boolean canAttempt(User u) {
        return !u.locked && u.attempts < maxAttempts;
    }

    void login(String enteredPassword) {
        if (!canAttempt(this)) {
            System.out.println(username + ": Account is LOCKED. Login not allowed.");
            return;
        }

        if (password.equals(enteredPassword)) {
            attempts = 0;
            System.out.println(username + ": Login successful.");
        } else {
            attempts++;
            System.out.println(username + ": Incorrect password. Attempt "
                    + attempts + " of " + maxAttempts);
            if (attempts >= maxAttempts) {
                locked = true;
                System.out.println(username + ": Account locked.");
            }
        }
    }
}

public class security {
    public static void main(String[] args) {
        User u1 = new User("aarthi", "pass1");
        User u2 = new User("kumar", "pass2");
        User u3 = new User("priya", "pass3");

        // User 1: successful login
        u1.login("pass1");

        // User 2: three wrong attempts, then locked
        u2.login("wrong1");
        u2.login("wrong2");
        u2.login("wrong3");
        u2.login("pass2");     // correct password, but account is already locked

        // User 3: one wrong attempt, then success
        u3.login("wrong");
        u3.login("pass3");


        System.out.println("Can aarthi try again? " + User.canAttempt(u1));
        System.out.println("Can kumar try again?  " + User.canAttempt(u2));
        System.out.println("Can priya try again?  " + User.canAttempt(u3));
    }
}
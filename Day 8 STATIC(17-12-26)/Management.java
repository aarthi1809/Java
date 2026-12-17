class AppConfig {
    // Static variables: shared across the whole application
    static String appName;
    static String version;
    static int maxSessions;

    // Static block: runs once, when the class is loaded
    static {
        System.out.println("Static block executed");
        appName = "StudentPortal";
        version = "2.0";
        maxSessions = 100;
    }
    // Static method: display configuration details
    static void displayConfig() {
        System.out.println("Application Name : " + appName);
        System.out.println("Version          : " + version);
        System.out.println("Max Sessions     : " + maxSessions);

    }

    // Static method: check whether a version is supported
    static boolean isVersionSupported(String v) {
        return version.equals(v);
    }
}

public class Management {
    public static void main(String[] args) {
        // No object of AppConfig is created anywhere
        AppConfig.displayConfig();
        AppConfig.displayConfig();   // static block does NOT run again

        System.out.println("Is 2.0 supported? " + AppConfig.isVersionSupported("2.0"));
        System.out.println("Is 1.0 supported? " + AppConfig.isVersionSupported("1.0"));
    }
}
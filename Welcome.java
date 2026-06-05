/**
 * Welcome to Kalai's GitHub Repository
 * 
 * This is a simple welcome program that demonstrates a basic Java application.
 */

public class Welcome {

    /**
     * Main method - Entry point of the application
     * 
     * @param args Command line arguments
     */
    public static void main(String[] args) {
        // Create an instance and display welcome message
        Welcome welcomeApp = new Welcome();
        welcomeApp.displayWelcome();
    }

    /**
     * Displays a welcome message to the console
     */
    public void displayWelcome() {
        System.out.println("╔════════════════════════════════════════╗");
        System.out.println("║  Welcome to Kalai's GitHub Repository  ║");
        System.out.println("║                                        ║");
        System.out.println("║  New GitHub Process Learning Journey   ║");
        System.out.println("╚════════════════════════════════════════╝");
        System.out.println();
        System.out.println("Hello, World! 👋");
        System.out.println("This is the beginning of an amazing coding adventure!");
        System.out.println();
        printSystemInfo();
    }

    /**
     * Prints system information
     */
    private void printSystemInfo() {
        System.out.println("--- System Information ---");
        System.out.println("Java Version: " + System.getProperty("java.version"));
        System.out.println("OS Name: " + System.getProperty("os.name"));
        System.out.println("User Name: " + System.getProperty("user.name"));
        System.out.println();
        System.out.println("Happy Coding! 🚀");
    }
}

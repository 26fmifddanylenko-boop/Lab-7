import java.io.Console;
import java.util.Scanner;

public class Gatekeeper {
    public static void main(String[] args) {
        String username;
        String password;
        Console console = System.console();

        if (console != null) {
            username = console.readLine("Username: ");
            char[] passwordChars = console.readPassword("Password: ");
            password = new String(passwordChars);
        } else {
            System.out.println("Console is unavailable; using Scanner fallback.");
            Scanner scanner = new Scanner(System.in);
            System.out.print("Username: ");
            username = scanner.nextLine();
            System.out.print("Password: ");
            password = scanner.nextLine();
        }

        if ("admin".equals(username) && "java123".equals(password)) {
            System.out.println("Access Granted");
        } else {
            System.err.println("Access Denied");
        }
    }
}
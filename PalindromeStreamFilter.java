import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class PalindromeStreamFilter {
    public static void main(String[] args) {
        try (BufferedReader reader =
                     new BufferedReader(new InputStreamReader(System.in))) {
            System.out.println("Enter text (type QUIT to stop):");

            String line;
            while ((line = reader.readLine()) != null) {
                if ("QUIT".equals(line)) {
                    break;
                }

                String reversed = new StringBuilder(line).reverse().toString();
                if (line.equals(reversed)) {
                    System.err.println("Palindrome: " + line);
                } else {
                    System.out.println("Not a palindrome: " + line);
                }
            }
        } catch (IOException e) {
            System.err.println("Input error: " + e.getMessage());
        }
    }
}
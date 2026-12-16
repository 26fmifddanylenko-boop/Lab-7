import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Locale;
import java.util.Scanner;

public class ConsoleIODrills {
    public static void main(String[] args) {
        // Drill1: BufferedWriter wraps FileWriter.
        // Buffering collects small writes and sends them in larger batches,
        // reducing expensive disk operations.
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("drill-output.txt"))) {
            writer.write("Buffered writing is efficient.");
            writer.newLine();
        } catch (IOException e) {
            System.err.println(e.getMessage());
        }

        // Drill2: Read and print exactly the first three lines, if available.
        try (BufferedReader reader = new BufferedReader(new FileReader("students.csv"))) {
            for (int i = 0; i < 3; i++) {
                String line = reader.readLine();
                if (line == null) break;
                System.out.println(line);
            }
        } catch (IOException e) {
            System.err.println("Could not read file: " + e.getMessage());
        }

        // Drill3: System.lineSeparator() uses the platform's line ending.
        try (FileWriter writer = new FileWriter("two-lines.txt")) {
            writer.write("First line" + System.lineSeparator());
            writer.write("Second line" + System.lineSeparator());
        } catch (IOException e) {
            System.err.println(e.getMessage());
        }
        // It is preferred to hard-coded \n because Windows, Linux and macOS
        // use different line-separator conventions.

        // Drill4: Read typed values from a String.
        String productData = "Apples 5.50 10";
        try (Scanner scanner = new Scanner(productData)) {
            String item = scanner.next();
            double price = scanner.nextDouble();
            int quantity = scanner.nextInt();
            System.out.println(item + " " + price + " " + quantity);
        }

        // Drill5: A semicolon is the token delimiter.
        try (Scanner scanner = new Scanner("Java;Python;C++;Ruby")) {
            scanner.useDelimiter(";");
            while (scanner.hasNext()) System.out.println(scanner.next());
        }

        // Drill6: Germany uses comma as the decimal separator.
        try (Scanner scanner = new Scanner("5,33")) {
            scanner.useLocale(Locale.GERMANY);
            System.out.println("German decimal: " + scanner.nextDouble());
        }

        // Drill7: Send an error message to standard error.
        try {
            throw new IllegalArgumentException("Intentional example exception");
        } catch (IllegalArgumentException e) {
            System.err.println("Error: " + e.getMessage());
        }

        // Drill8: Bridge from byte input to character input, then buffer it.
        BufferedReader consoleReader =
                new BufferedReader(new InputStreamReader(System.in));
        System.out.println("InputStreamReader and BufferedReader are ready.");
        // Do not read here, so the remaining tasks can be run separately.
    }
}
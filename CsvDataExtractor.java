import java.io.File;
import java.io.FileNotFoundException;
import java.util.Locale;
import java.util.Scanner;

public class CsvDataExtractor {
    public static void main(String[] args) {
        File file = new File("students.csv");

        try (Scanner scanner = new Scanner(file)) {
            scanner.useDelimiter("(, )|(; )");
            scanner.useLocale(Locale.US);

            while (scanner.hasNext()) {
                String name = scanner.next();
                double midterm = scanner.nextDouble();
                double finalExam = scanner.nextDouble();
                double average = (midterm + finalExam) / 2.0;

                System.out.format(Locale.US,
                        "Student: %s | Average: %.2f%n", name, average);
            }
        } catch (FileNotFoundException e) {
            System.err.println("students.csv was not found: " + e.getMessage());
        }
    }
}
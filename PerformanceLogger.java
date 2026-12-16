import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class PerformanceLogger {
    private static final int NUMBER_OF_LINES = 10_000;
    private static final String FILE_NAME = "log.txt";

    private static long writeWithFileWriter() throws IOException {
        long start = System.currentTimeMillis();
        try (FileWriter writer = new FileWriter(FILE_NAME)) {
            for (int i = 1; i <= NUMBER_OF_LINES; i++) {
                writer.write("Log entry #" + i + System.lineSeparator());
            }
        }
        return System.currentTimeMillis() - start;
    }

    private static long writeWithBufferedWriter() throws IOException {
        long start = System.currentTimeMillis();
        try (BufferedWriter writer =
                     new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (int i = 1; i <= NUMBER_OF_LINES; i++) {
                writer.write("Log entry #" + i);
                writer.newLine();
            }
        }
        return System.currentTimeMillis() - start;
    }

    public static void main(String[] args) {
        try {
            long plainTime = writeWithFileWriter();
            long bufferedTime = writeWithBufferedWriter();

            System.out.println("FileWriter time: " + plainTime + " ms");
            System.out.println("BufferedWriter time: " + bufferedTime + " ms");
        } catch (IOException e) {
            System.err.println("File writing failed: " + e.getMessage());
        }
    }
}
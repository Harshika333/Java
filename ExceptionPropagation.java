
import java.io.IOException;

public class ExceptionPropagation {
    static void readFile() throws IOException {
        throw new IOException("File not found!");
    }

    // Caller method handles the exception
    public static void main(String[] args) {

        try {
            readFile();
        }
        catch (IOException e) {
            System.out.println("Exception handled: " + e.getMessage());8
        }

        System.out.println("Program continues...");
    }
}

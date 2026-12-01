
import java.util.Scanner;

public class Rollnumberpositive {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Student Full Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Roll Number: ");
        int rollNo = sc.nextInt();

        System.out.print("Enter Marks (1-100): ");
        double marks = sc.nextDouble();

        if (rollNo > 0 && marks >= 1 && marks <= 100) {

            System.out.println("\n--- Student Details ---");
            System.out.println("Name: " + name);
            System.out.println("Roll Number: " + rollNo);
            System.out.println("Marks: " + marks);

        } else if (rollNo <= 0) {

            System.out.println("Invalid Roll Number! It must be positive.");

        } else {

            System.out.println("Invalid Marks! Marks must be between 1 and 100.");
        }

        sc.close();
    }
}

public class staticandinstance {
    static String collegeName = "Saraswati College of Engineering";
    String studentName;

    staticandinstance(String studentName) {
        this.studentName = studentName;
    }

    void display() {
        System.out.println("Student Name: " + studentName);
        System.out.println("College Name: " + collegeName);
    }

    public static void main(String[] args) {

        staticandinstance s1 = new staticandinstance("Harshika");
        staticandinstance s2 = new staticandinstance("Aditi");
        staticandinstance s3 = new staticandinstance("Gorash");

    
        s1.display();
        s2.display();
        s3.display();

        staticandinstance.collegeName = "SCOE";

        System.out.println("After changing college name:");

        s1.display();
        s2.display();
        s3.display();
    }
}


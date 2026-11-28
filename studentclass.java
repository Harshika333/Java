class Student {
    String name;
    int rollNo;
    String subject;

    // Constructor
    Student(String name, int rollNo, String subject) {
        this.name = name;
        this.rollNo = rollNo;
        this.subject = subject;
    }

    // Display student information
    void displayStudentInfo() {
        System.out.println("Name: " + name);
        System.out.println("Roll No: " + rollNo);
        System.out.println("Subject: " + subject);
        System.out.println("                      ");
    }
}

public class studentclass {
    public static void main(String[] args) {

        Student s1 = new Student("Aditi", 12, "Data Science");
        Student s2 = new Student("Rohit", 11, "Maths");
        Student s3 = new Student("Priya", 10, "Science");

        s1.displayStudentInfo();
        s2.displayStudentInfo();
        s3.displayStudentInfo();
    }
}
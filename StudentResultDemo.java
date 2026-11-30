class StudentResult {
    String name;
    int rollNo;
    int[] marks;

    StudentResult(String name, int rollNo, int[] marks) {
        this.name = name;
        this.rollNo = rollNo;
        this.marks = marks;
    }

    void displayResult() {
        int sum = 0;

        for (int mark : marks) {
            sum += mark;
        }

        double average = (double) sum / marks.length;

        System.out.println("Name: " + name);
        System.out.println("Roll No: " + rollNo);
        System.out.println("Total Marks: " + sum);
        System.out.println("Average: " + average);
    }
}

public class StudentResultDemo {
    public static void main(String[] args) {
        int[] marks = {80, 75, 90};

        StudentResult student = new StudentResult("Aditi", 12, marks);
        student.displayResult();
    }
}

public class Student12 {

    static class Student {
        static String institute = "The Tech forge Academy";
        int rollNo;

        Student(int rollNo) {
            this.rollNo = rollNo;
        }

        static void showInstitute() {
            System.out.println(institute);
        }

        void showStudent() {
            System.out.println("Roll No: " + rollNo);
        }
    }

    public static void main(String[] args) {

        Student.showInstitute();

        Student a = new Student(101);
        Student b = new Student(102);

        a.showStudent();
        b.showStudent();
    }
}

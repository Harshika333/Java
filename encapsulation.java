public class encapsulation {

    private int age = 20;

    public int getAge() {
        return age;
    }

    public void checkVoting() {
        if (age >= 18) {
            System.out.println("You can vote");
        } else {
            System.out.println("You are underage to vote");
        }
    }

    public static void main(String[] args) {
        encapsulation obj = new encapsulation();

        System.out.println("Age: " + obj.getAge());
        obj.checkVoting();
    }
}
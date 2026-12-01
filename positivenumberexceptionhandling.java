public class positivenumberexceptionhandling {
       static void checkNumber(int number) {

        if (number <= 0) {
            throw new IllegalArgumentException("Number must be positive!");
        }

        System.out.println("Valid number: " + number);
    }

    public static void main(String[] args) {

        try {
            checkNumber(-5);
        }
        catch (IllegalArgumentException e) {
            System.out.println("Exception: " + e.getMessage());
        }
    }
} 


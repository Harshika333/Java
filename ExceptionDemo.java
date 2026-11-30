//try
public class ExceptionDemo {
    public static void main(String[] args) {
        System.out.println("Program starts");
        try {
            int result = 10 / 0;
            System.out.println("Result: " + result);
        } catch (ArithmeticException e) {
            System.out.println("Cannot divide by zero");
        }

        System.out.println("Program continues");
    }
}

/*//Multiple catch block
try {
    int [] values = 10 / 20;
    System.out.println(values [5]);
}
catch (ArrayIndexOutOfBoundsException e) {
    System.out.println("Invalid array position:");
} catch (Exception e) {
    System.out.println("Exception occurred:");
}
system.out.println("some other Problem occured")*/

/* Finally */
/* throw */
/* throws */

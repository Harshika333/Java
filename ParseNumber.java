public class ParseNumber {
    public static void main(String[] args) {
        String input = "dasxwe1";
        try {
            int number = Integer.parseInt(input);
            System.out.println(number);
        } catch (NumberFormatException e) {
            System.out.println("Please provide digits only.");
        } finally {
            System.out.println("Input Processing finished.");
        }
    }
    
}

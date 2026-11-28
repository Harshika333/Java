
public class arraycal  {
    public static void main(String[] args) {

        int[] number = {15, 19, 29, 10, 28};

        int sum = 0;
        int min = number[0];
        int max = number[0];

        for (int i = 0; i < number.length; i++) {

            sum += number[i];

            if (number[i] < min) {
                min = number[i];
            }
            if (number[i] > max) {
                max = number[i];
            }
        }

        double avg = (double) sum / number.length;

        System.out.println("Sum = " + sum);
        System.out.println("Minimum = " + min);
        System.out.println("Maximum = " + max);
        System.out.println("Average = " + avg);
    }
}
     
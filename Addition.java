public class Addition {
    public static void main(String[] args) {
        int sum = 0;
        Arthmetic obj = new Arthmetic();
        sum = obj.add(10, 20);

        System.out.println("Addition of two numbers is: " + sum);

    }
    static class Arthmetic {
        public int add(int a, int b) {
            return a + b;
        }
    }
    
}

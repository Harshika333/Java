public class overloading {
    public static void main(String[] args) {
        OverloadMethod obj = new OverloadMethod();

        System.out.println(obj.addition(10, 20));
        System.out.println(obj.addition(10, 20, 30));
        System.out.println(obj.addition(10.5, 20.5));
        System.out.println(obj.addition(10.5, 20.5, 30.5));
    }
}

class OverloadMethod {
    int addition(int a, int b) {
        return a + b;
    }

    int addition(int a, int b, int c) {
        return a + b + c;
    }

    double addition(double a, double b) {
        return a + b;
    }

    double addition(double a, double b, double c) {
        return a + b + c;
    }
}
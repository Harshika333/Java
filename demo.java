
public class demo {
    public static void main(String[] args) {

        int res = 0;
        demo2 obj = new demo2();
        res = obj.num3;

        int res2 = 0;
        demo1 obj2 = new demo1();
        res2 = obj2.num1;

        System.out.println(res);
        System.out.println(res2);
    }
}

class demo1 {
    int num1 = 10;
    int num2 = 20;

    void display() {
        System.out.println("inside display");
    }

    void fun() {
        System.out.println("inside fun");
    }
}

class demo2 {
    int num3 = 30;
    int num4 = 40;

    void display2() {
        System.out.println("inside display 2");
    }

    void fun2() {
        System.out.println("inside fun 2");
    }
}

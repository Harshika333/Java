public class superkeyword {
    public static void main(String[] args) {
        derived obj = new derived(10, 20, 30, 40);
        obj.display();
    }
}

class Base {
    Base() {
        System.out.println("Inside base default constructor");
    }

    Base(int x, int y) {
        System.out.println("Inside base parameterized constructor");
    }

    void display() {
        System.out.println("Inside display");
    }
}

class derived extends Base {
    derived(int x, int y, int z, int w) {
        super(x, y);
        System.out.println("Inside derived parameterized constructor");
    }

    @Override
    void display() {
        super.display();
        System.out.println("Inside display derived");
    }
}
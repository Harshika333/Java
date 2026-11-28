public class superkeyword {
    public static void main(String[] args) {
        derived obj = new derived(10,20,30,40);
        obj.display();
    }
    
}
class Base {
    Base(){
        System.out.println("inside base defualt constructor");
    }
    Base(int x, int y) {
        System.out.println("inside base parameterized constructor");
    }
    
    void display() {
        System.out.println("inside display");
    }
}
class derived extends Base {
    Derived(int x, int y, int z, int w) {
        super(x,y);
        System.out.println("inside derived parameterized constructor");
    }

    void display() {
        super.display();
        System.out.println("inside display derived ");
    }
}
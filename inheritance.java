//inhertance is an object oriented programming concept where one class can inherit the properties and methods of another class. In Java, inheritance is achieved using the "extends" keyword.
//the child class can use accessible members of the parent class and can also override the methods of the parent class to provide its own implementation. Inheritance promotes code reusability and establishes a relationship between classes.
// **types of inheritance: 
// 1)single- one class extends to parent class 
// 2)multilevel- a class extends a class that itself extends to another class 
// 3)hierarchical- multiple child classes extend to same parent class 
// 4)multiple inheritance of classes- one class extends more than one class (not supported in java) 
// 5)multiple inheritance of type - interfaceA class can implement multiple interfaces. 

public class inheritance {
    public static void main(String[] args) {
        Derived obj= new Derived ();
        obj.fun();
        int res = obj.num1;
    }
}
    
class base{
    int num1 =10 ;
    protected int num2 = 20;

    void display(){
        System.out.println("inside display");
    }
    void fun(){
        System.out.println("inside fun");
    }
}

class Derived extends base{
    int num3 = 30;
    int num4 = 40;

    void display2() {
        System.out.println("inside display 2" +num2);
    }

    void fun2() {
        System.out.println("inside fun 2");
     }
}
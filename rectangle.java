public class rectangle {
    public static void main(String[] args) {
        int length = 10;
        int breadth = 6;

        int area = calculateArea(length, breadth);
        System.out.println("Area of the rectangle: " + area);
    }

    public static int calculateArea(int length, int breadth) {
        return length * breadth;
    }
    
}

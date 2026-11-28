class Payment {
    void pay(double amount) {
        System.out.println("generic payment" + amount);
    }
}
class Cardpayment extends Payment {
    void pay(double amount) {
        System.out.println("Paid by card:  " + amount);
    }
}
class UpiPayment extends Payment {
@Override 
    void pay(double amount) {
        System.out.println("Paid by UPI" + amount);
    }
}
public class Polymorphism {
    public static void main(String[] args) {
        Payment payment;
        payment = new Cardpayment();
        payment.pay(15000);
    }           
    
}

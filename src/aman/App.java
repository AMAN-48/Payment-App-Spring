package aman;


public class App {
    public static void main(String[] args) {
        IPayment p1=new AmexCardPayment();
//
//        IPayment p2=new CreditCardPayment();
// Constructo injection

        PaymentService ps=new PaymentService(p1);

        // Setter Injection
//        ps.setPayment(p2);

       ps.doPayment(5.00);

    }
}
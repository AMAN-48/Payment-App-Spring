package aman;

public class CreditCardPayment implements IPayment{
    @Override
    public boolean processPayment(double billAmt) {
        //Logic
        System.out.println("Credit  Payment Processed...");
        return true;
    }
}

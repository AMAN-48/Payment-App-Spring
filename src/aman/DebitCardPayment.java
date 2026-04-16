package aman;

public class DebitCardPayment implements IPayment{
    @Override
    public boolean processPayment(double billAmt) {
        // Logic
        System.out.println("Debit card payment processed...");
        return true;
    }
}

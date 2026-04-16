package aman;

public class AmexCardPayment implements IPayment{
    @Override
    public boolean processPayment(double billAmt) {
        //Logic
        System.out.println("Amex  Payement Processed...");
        return true;
    }
}

package aman;

public class SodexoCardPayment implements IPayment{
    @Override
    public boolean processPayment(double billAmt) {
        //Logic
        System.out.println("Sodexo Payment processed...");
        return true;
    }
}

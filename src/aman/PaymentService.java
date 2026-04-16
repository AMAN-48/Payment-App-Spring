package aman;

public class PaymentService {
    private IPayment payment;

    public PaymentService(){

    }
    public PaymentService(IPayment payment){
        this.payment=payment;

    }
//    public void setPayment (IPayment payment){
//        this.payment=payment;
//    }
    public void doPayment(double billAmt){
       boolean status= payment.processPayment(billAmt);
       if(status){
           System.out.println("printing reciet");
       }else{
           System.out.println("payment declined");
       }
    }
}

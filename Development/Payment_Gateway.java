package Development;

interface PaymentMethod {
    void pay(double amount);
}

class CreditCardPayment implements PaymentMethod{
    @Override 
    public void pay(double amount){
        System.out.println("Processing Credit Card Payment of : " + amount);
    }
}

class UpiPayment implements PaymentMethod{
    @Override
    public void pay(double amount){
        System.out.println("Processing UPI Payment of : " + amount);
    }
}

class NetBankingPayment implements PaymentMethod{
    @Override
    public void pay(double amount){
        System.out.println("Processing Net Banking Payment of : " + amount);
    }
}

public class Payment_Gateway {
    
    public static void main(String[] args) {
        PaymentMethod payment1 = new UpiPayment();
        PaymentMethod payment2 = new CreditCardPayment();
        PaymentMethod payment3 = new NetBankingPayment();

        payment1.pay(1500);
        payment2.pay(2500);
        payment3.pay(5000);
    }
}

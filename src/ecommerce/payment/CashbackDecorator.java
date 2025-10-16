package ecommerce.payment;
public class CashbackDecorator extends PaymentDecorator {
    private double cashbackPercent;
    public CashbackDecorator(Payment payment, double cashbackPercent) {
        super(payment);
        this.cashbackPercent = cashbackPercent;
    }
    @Override
    public void pay(double amount) {
        super.pay(amount);
        double cashback = amount * cashbackPercent / 100;
        System.out.println("You earned $" + cashback + " cashback points!");
    }
}
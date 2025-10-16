package ecommerce.payment;
public class FraudDetectionDecorator extends PaymentDecorator {
    public FraudDetectionDecorator(Payment payment) {
        super(payment);
    }
    @Override
    public void pay(double amount) {
        System.out.println("Fraud Detection: Analyzing transaction for suspicious activity...");
        super.pay(amount);
        System.out.println("Fraud Detection: No issues found. Payment logged securely.");
    }
}
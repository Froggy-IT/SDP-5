package ecommerce;
import ecommerce.model.*;
import ecommerce.payment.*;
import ecommerce.facade.CheckoutFacade;
public class Main {
    public static void main(String[] args) {
        Customer c1 = new Customer("Aruzhan", "aruzhan@mail.com");
        Cart cart1 = new Cart();
        cart1.addItem("Laptop", 1000);
        cart1.addItem("Mouse", 50);
        Customer c2 = new Customer("Kelly", "kelly@mail.com");
        Cart cart2 = new Cart();
        cart2.addItem("Headphones", 200);
        Payment creditPayment = new CreditCardPayment("1234-5678-9012");
        creditPayment = new DiscountDecorator(creditPayment, 10);
        creditPayment = new FraudDetectionDecorator(creditPayment);
        Payment paypalPayment = new PayPalPayment("kelly@paypal.com");
        paypalPayment = new CashbackDecorator(paypalPayment, 5);
        CheckoutFacade checkout = new CheckoutFacade();
        checkout.processOrder(cart1, c1, creditPayment);
        checkout.processOrder(cart2, c2, paypalPayment);
    }
}

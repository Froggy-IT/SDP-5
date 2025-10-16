package ecommerce.facade;
import ecommerce.model.Cart;
import ecommerce.model.Customer;
import ecommerce.payment.Payment;
public class CheckoutFacade {
    public void processOrder(Cart cart, Customer customer, Payment payment) {
        System.out.println("\n===== CHECKOUT STARTED =====");
        System.out.println("Customer: " + customer.getName());
        System.out.println("Items: " + cart.getItems());
        System.out.println("Total before discounts: $" + cart.getTotal());
        payment.pay(cart.getTotal());
        sendReceipt(customer);
        sendNotification(customer);
        System.out.println("===== CHECKOUT COMPLETE =====\n");
    }
    private void sendReceipt(Customer customer) {
        System.out.println("Receipt sent to " + customer.getEmail());
    }
    private void sendNotification(Customer customer) {
        System.out.println("Notification: Thank you, " + customer.getName() + "!");
    }
}
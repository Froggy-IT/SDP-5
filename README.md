This project demonstrates an e-commerce checkout system using the Decorator and Facade design patterns. It shows how to flexibly add new payment features and simplify the checkout process.
The Payment interface is implemented by CreditCardPayment and PayPalPayment. Using the Decorator pattern, extra features such as discounts, cashback, and fraud detection can be added dynamically. 
For example, a credit card payment can be wrapped with a discount and fraud detection at the same time.
The Facade pattern is represented by the CheckoutFacade class, which combines all steps — applying discounts, processing payments, and sending receipts — into one simple method, processOrder(cart, customer, payment).
The demo includes two cases: Credit Card with 10% discount and fraud detection, and PayPal with 5% cashback. This project highlights how design patterns help build flexible and maintainable e-commerce systems.

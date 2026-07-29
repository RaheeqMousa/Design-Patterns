# Strategy Design Pattern
Define a family of algorithms, encapsulate each one, and make them interchangeable Strategy lets the algorithm vary independently from clients that use it.

## Why do we use it?
We use Strategy when a class has different possible behaviors that may change.

## In this system

instead of writing all algorithms in one class, like below:
```
class Order {
    public void pay(String type){

        if(type.equals("Cash")){
            // cash payment logic
        }
        else if(type.equals("Card")){
            // card payment logic
        }
        else if(type.equals("PayPal")){
            // paypal payment logic
        }

    }
} 
```

This makes the code hard to maintain, because everytime we want to add a payment algorithm we have to modify order class.

To solve this problem we created PaymentStrategy interface.
Each payment method has its own class that implements this interface, and now
the order class can use any payment strategy without knowing how the payment is performed.

```mermaid
classDiagram
    class PaymentStrategy {
        <<interface>>
        +pay(amount) void
    }
    class CashPayment {
        +pay(amount) void
    }
    class CreditCardPayment {
        +cardNumber string
        +pay(amount) void
    }
    PaymentStrategy <|.. CashPayment
    PaymentStrategy <|.. CreditCardPayment
```

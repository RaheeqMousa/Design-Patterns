# Adapter Design Pattern
Convert the interface of a class into another interface clients expect. Adapter lets
classes work together that couldn't otherwise because of incompatible interfaces.

## Why we use it?
Adapter is used to make incompatible classes work together.

## In this system
first, suppose that PayPalAPI is an external service

In othis Order system, Adapter is used to connect external services with your code when their interfaces are different.

our system expects
```
pay(amount)
```
but the PayPal provides
```
makePayment(amount)
```
Therefore, the Adapter allows the Order system to use PayPal without
changing the existing payment code. It separates our system from the external
service and makes it easier to add other payment providers in the future.
````mermaid
classDiagram

    class PaymentProcessor {
        <<interface>>
        +pay(amount: double)
    }

    class PayPalAdapter {
        -paypalAPI: PayPalAPI
        +pay(amount: double)
    }

    class PayPalAPI {
        +makePayment(amount: double)
    }

    PaymentProcessor <|.. PayPalAdapter
    PayPalAdapter --> PayPalAPI : uses

````

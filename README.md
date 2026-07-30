# Abstract Factory Design Pattern
Abstract Factory is a creational design pattern that provides an interface
for creating families of related objects without specifying their concrete
classes.

## Why we use it?
Abstract Factory provides a way to create families of related objects while hiding their concrete classes from the client.

## In this system

if we didn't used Abstract Factory, the Main code will be like below:
```
Order order;
Payment payment;

if(type.equals("gift")) {
    order = new GiftOrder(customer);
    payment = new CCPayment();

} else if(type.equals("normal")) {
    order = new NormalOrder(customer);
    payment = new CashPayment();
}
```

if we added a new type, the Main code must be modified
in this system we moved this job to the abstract factory,
```
public interface OrderFactory {

    Order createOrder(Customer customer);
    Payment createPayment();
}
```
```
OrderFactory factory= new GiftFactory();
Order order=factory.createOrder(customer);

Payment payment= factory.createPayment();
```
Abstract Factory solves the problem of creating related objects
by encapsulating the creation logic inside a factory, so the client
depends on abstractions (OrderFactory, Order, Payment) instead of
concrete classes (GiftOrder, CCPayment).

```mermaid
classDiagram

class OrderFactory {
    <<interface>>
    +createOrder(Customer) Order
    +createPayment() Payment
}

class NormalFactory {
    +createOrder(Customer) Order
    +createPayment() Payment
}

class GiftFactory {
    +createOrder(Customer) Order
    +createPayment() Payment
}


class Order {
    <<abstract>>
}

class NormalOrder
class GiftOrder


class Payment {
    <<interface>>
}

class CashPayment
class CCPayment


OrderFactory <|.. NormalFactory
OrderFactory <|.. GiftFactory

Order <|-- NormalOrder
Order <|-- GiftOrder

Payment <|.. CashPayment
Payment <|.. CCPayment


NormalFactory --> NormalOrder
NormalFactory --> CashPayment

GiftFactory --> GiftOrder
GiftFactory --> CCPayment
```
## Comparison with similar design patterns
### Factory Method vs. Abstract Factory
Factory Method:
- Creates one type of object.
- Subclasses decide which concrete class to create.

Abstract Factory:
- Creates a family of related objects.
- A factory creates multiple objects that belong together.

### Abstract Factory vs. Singleton
Abstract Factory: how to create related objects.
singleton: how to ensure only one object exist.

### Abstract Factory vs. Builder
Builder: decides how to construct one object.
abstract factory: creates one complex objects.

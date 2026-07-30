# Factory Method Design Pattern
Factory Method is a design pattern that lets a class create objects
without knowing the exact class of the object. The subclasses
decide which concrete object to instantiate.

## Why we use it
- When we add new types we add new class instead of editing the existing code
- object creation logic is organized
- classes now depends on abstraction not concreete class. Therefore, the system becomes loosly coupled

## In this system
in oour order system, Factory Method design pattern is used to create 
different order types (NormalOrder, GiftOrder) without letting the main code
knowing how it was created.

instead of writing 
```Order order= new GiftOrder(customer)```

we used Factory Method:
```
OrderFactory factory= new GiftFactory();
Order order1 = factory.createOrder(customer);
```
The factory decides which ordeer object will be created. Therefore, when we add new 
order types it becomes easier, and the coupling between the system and
specific order classes becomes loosly.

The Factory Method itself is createOrder().

without Factory method the code will be
```
Order order;
String orderType = "Gift";
if(orderType.equals("Gift")) {
    order = new GiftOrder(customer);
}
else if(orderType.equals("Normal")) {
    order = new NormalOrder(customer);
}
else {
    order = new ExpressOrder(customer);
}
```
The main code depends on order type, and thatcreates tightly coupling
also adding new type will lead us to change the existing code.

```
mermaid
classDiagram

class OrderFactory {
    <<abstract>>
    +createOrder(Customer) Order
}

class NormalFactory {
    +createOrder(Customer) Order
}

class GiftFactory {
    +createOrder(Customer) Order
}

class Order {
    <<abstract>>
}

class NormalOrder
class GiftOrder


OrderFactory <|-- NormalFactory
OrderFactory <|-- GiftFactory

Order <|-- NormalOrder
Order <|-- GiftOrder

NormalFactory --> NormalOrder
GiftFactory --> GiftOrder
```

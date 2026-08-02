# Observer
Observer Design Pattern is a behavioral pattern that creates a
one-to-many relationship between a subject and its observers. When the subject's state changes,
all dependent observers are notified and updated automatically, ensuring synchronized communication.

## What is the purpose of using it?
Allow one object to automatically notify other objects when something changes, without knowing who those objects are or what they do.
and that is introduce loose coupling between subject and observers.

## In this system
In this system, when the Order status changes, both the Customer and the DeliveryService are notified automatically.
- DeliveryService class Implements observer because it needs to be notify for every change on their order.
- Order class implements Subject interface since it is the thing being observed (watched).
- Order class Implements observer because it needs to take action when a change on the order status happened (for example: preparing shippment)

when order status is updated notifyObservers will be called which is in
its purpose calls the update method for every registered observer

## Components of Observer Pattern
- Subject: The object being observed that maintains observers and sends notifications when its state changes.
- Observer Interface: Defines the update method that all observers must implement to receive notifications.
- Concrete Observers: Classes that implement the Observer interface and define how they react to updates.

## Comparison with similar Design Pattern
### Observer vs. Strategy
- observer notifies observer objects with something changes
- strategy changes how an operation is executed (different behavior)

### Observer vs. State
- state changes the object's behavior based on the object's current state.
- observer changes other objects by sending notifications.


reference: Design Patterns Elements of Reusable Object Oriented Software Book

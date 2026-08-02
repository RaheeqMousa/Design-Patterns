# State Design Pattern
State design pattern is an object behavioral pattern that allows an object 
to alter its behavior when its internal state changes. The object will appear 
to change its class.

## Why we use it?
We use the State Design Pattern to allow an object to change its behavior when 
its internal state changes, without using many if/else or switch statements.

# In this System
In this system, order has different states Pending -> Paid
So we created 
- OrderState which is an interface that defines the state behavior 
- PendingState
- PaidState
without state pattern, the order class would contain
```
if(status == PENDING){
    // pay
}
else if(status == PAID){
    // already paid
}
```
and as states are added, the order class becomes full of conditions and hard to maintain.

## State design pattern
- State interface: Defines the behavior that all states must implement.
- Concrete states: Classes that implements the interface and define
the specific behavior of the state.
- Context Class: The object that behavior changes. It contains a reference
to the current state.

## Comparison with similar Design Pattern
### State vs. Strategy
- state changes the object's behavior based on the object's current state.
- strategy changes how an operation is executed (different behavior)

### State vs. Observer
- state changes the object's behavior based on the object's current state.
- observer changes other objects by sending notifications.

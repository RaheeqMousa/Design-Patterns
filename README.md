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

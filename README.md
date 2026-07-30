# Builder Design Pattern
Separate the construction of a complex object from its representation so that the
same construction process can create different representations.

## Why we use it?
Instead of using constructors with large paramaters, Builder helps 
set values with readable methods. 

## In this system
In this system, the Order class contains alot of details:
- customer
- shipping notes
- shipping address
- status
- items

Instead of writing Order order = new Order(customer, "Ramallah", "Deliver after 5 PM", "ABC5","Happy Birthday");
we used OrderBuilder
```
Order order1 = new Order.OrderBuilder(customer)
    .setShippingAddress("Ramallah, Al-Irsal Street")
    .setShippingNotes("Deliver it after 5 PM")
    .setGiftMsg("Happy Birthday!")
    .setCopunCode("ABC5")
    .addItem(item1)
    .addItem(item2)
    .build();
```
The builder set all requires and optional properties then build() method
returns order object with these attributes.


reference: Design Patterns Elements of Reusable Object-Oriented Software Book.
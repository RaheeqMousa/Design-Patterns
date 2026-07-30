# Singleton Design Pattern
singleton defines an Instance operation that lets clients
access its unique instance. Instance is a class operation,
and it may be responsible for creating its own unique instance

## What it the purpose?
- Ensures a class has only one instance.
-  Provides a single access point to that instance.
-  Centralized management of shared services or recources.

## Comparison with similar design patterns
-singleton vs. builder
Singleton creates one object.
Builder focuses on creating complex objects step by step.

-Singleton vs. Factory Method/Abstract Factory
Singleton controls the number of created object (only one object is created)
Factory Method/abstract factory controls how objects are created.

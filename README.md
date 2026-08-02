# Singleton Design Pattern
singleton defines an Instance operation that lets clients
access its unique instance. Instance is a class operation,
and it may be responsible for creating its own unique instance

## What is the purpose?
- Ensures a class has only one instance.
-  Provides a single access point to that instance.
-  Centralized access to shared services or resources.

## Types of Singleton
### Eager Singleton
The instance of the singleton class is created once the class is loaded 
even if it is not used, and this waste resources. 
### Lazy Singleton
The instance of the singleton class is created only when the
getinstance() method is called, it saves resoucres, but it requires synchronization 
to be thread-safe.<br>
EX:
``` 
public static synchronized StorageManager getInstance(){ ... }
```

## Comparison with similar design patterns
-singleton vs. builder
Singleton creates one object.
Builder focuses on creating complex objects step by step.

-Singleton vs. Factory Method/Abstract Factory
Singleton controls the number of created object (only one object is created)
Factory Method/abstract factory controls how objects are created.

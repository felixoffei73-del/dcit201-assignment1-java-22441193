//Student Name: Felix Offei
//Student ID: 22441193
//Question Num2: Inheritance

# Question 2: Inheritance (Transport Fares)

## Class Hierarchy

The classes follow this inheritance structure:

```text
                  Vehicle
                 /   |    \
                /    |     \
            Trotro  Taxi  IntercityBus
                              |
                              |
                            VipBus
```

## Explanation

The Vehicle class is the parent class. It contains the common properties and methods shared by all vehicles, such as registration number, capacity, base fare and fare calculation.

Trotro, Taxi and IntercityBus inherit from Vehicle. Each subclass has its own additional property and behaviour.

VipBus inherits from IntercityBus because it is a special type of intercity bus.

Inheritance helps reduce repeated code because the subclasses can reuse the properties and methods of their parent classes.

## Why getRegistrationNumber() Cannot Be Overridden

The getRegistrationNumber() method in Vehicle was declared using the final keyword.

When I tried to override this method in Taxi, the compiler produced an error similar to:

```text
error: getRegistrationNumber() in Taxi cannot override
getRegistrationNumber() in Vehicle
overridden method is final
```

This happens because a method declared final cannot be overridden by a subclass.

The final keyword helps protect the method from being changed in child classes.

## Conclusion

Inheritance makes it possible to reuse code from a parent class while allowing child classes to have their own special properties and methods. It also makes the program easier to maintain.

## Error

java: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
overridden method is final.

## Explanation 

The error occurred because the getRegistrationNumber() method in the Vehicle class was declared as final. In Java, a method declared as final cannot be overridden by a subclass. Since Taxi inherits from Vehicle, it cannot provide another implementation of that method.
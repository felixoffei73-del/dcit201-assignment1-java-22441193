//StudentName: FELIX OFFEI
//Student ID: 22441193
//Question 4: Abstraction


# Question 4: Abstraction - Student Notification Service

## Description
This program uses abstraction to create a general Notification class
that is inherited by SMS, Email and Push Notification classes.

The Notification class contains common fields and methods while
each child class provides its own channel, recipient validation
and cost calculation.

## Abstract Class and Interface
Notification is an abstract class because it contains common data
and behaviour for all notification types, but its abstract methods
are implemented differently by the child classes.

Schedulable is an interface because it defines a scheduling
behaviour that can be implemented by classes that support scheduling.
SMS and Email implement this interface, while Push Notification does not.

## Polymorphism
NotificationService stores different notification objects in a
List of Notification. When send() is called, each object uses its
own overridden methods to determine its channel, recipient validity
and cost.

## Testing an Abstract Class
I tried creating an object directly from the Notification class
using:

Notification notification = new Notification("0241234567", "Hello");

The compiler reported an error similar to:

Notification is abstract; cannot be instantiated

This happens because an abstract class cannot be instantiated directly.
It must be extended by another class that provides implementations
for its abstract methods.

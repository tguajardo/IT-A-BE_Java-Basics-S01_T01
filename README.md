# Sprint 01 - Task 01

## Description

This project contains the solutions for **Tasca S1.01** of the **Desenvolupament web 2026-2027 - JAVA** course of the **IT Academy**.

### Concepts

- Inheritance and Polymorphism.

---

## Level 1 - Exercise 1 - Musical instrument

### Objective

Model different types of musical instruments using inheritance and polymorphism.

### Class Structure

The Abstract class `Instrument` contains:

- `name`
- `price`
- abstract method `play()`

The subclasses `WindInstrument`, `StringInstrument`, and `PercussionInstrument` provide their own implementation of the
`play()` method.

### Class Loading and Blocks

A static block, a non-static block (Instance initialization block) and a static method were added to the `Instrument` class:

```java
static {
    System.out.println("Instrument class loaded");
}
```

```java
{
    System.out.println(">Non-static block initiated.");
}
```

```java
public static String getStaticAttribute() {
    return staticAtribute;
}
```

These elements were added to observe when a class is loaded and when static and instance initialization blocks are executed.

### Analysis

A static block is executed when the JVM loads the class for the first time. This can occur in two situations:

- When the first object of the class is created.
- When a static member of the class is accessed.

An instance initialization block is executed every time a new object is created.

Output program via static method:
````text
Program Started: 
>Static block initiated.
>>Static attribute called.
````

Output program via Object creation:
```text
Program Started: 
First object.
>Static block initiated.
>Non-static block initiated.
Second object.
>Non-static block initiated.
Third object.
>Non-static block initiated.
"Està sonant un instrument de corda"
"Està sonant un instrument de vent"
"Està sonant un instrument de percussió"
`````

### Conclusion

The experiment demonstrates that:

- A Java class is loaded only once during program execution.
- Static blocks are executed only once, when the class is loaded.
- Accessing a static member can trigger class loading.
- Creating the first instance can also trigger class loading.
- Instance initialization blocks execute once for every object created.

## Level 1 - Exercise 2 - Cars

### Objective

Differences between `static` and `final` modifiers when applied to attributes and methods. How do they work with the 
constructor.

### First Point Analysis

```java
public class Car {

    private static final String brand = "Hyundai";
    private static String model;
    private final int power;

    public Car(String model, int power) {
        this.model = model;
        this.power = power;
    }
}
```

The implementation requires three attributes with different modifiers, leading to the following conclusions:

- **static**: defines a field or method as belonging to the class rather than to a specific object. All instances share
  the same value of a static field.
- **final**: prevents a field from being reassigned after initialization. An instance field marked as `final` is
  commonly initialized in the constructor.
- **static final**: combines both modifiers. The field belongs to the class and can only be assigned once during class
  initialization.

#### Point 1 Conclusions

- **power** can be initialized from the constructor because it is an instance attribute marked as `final`.
- **brand** cannot be modified after initialization because it is declared as `static final`.
- **model** affects all instances of the class because it is declared as `static` and therefore shared among all `Car`
  objects.
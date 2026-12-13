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

Differences between `static` and `final` modifiers when applied to attributes and methods. How do they work with the constructor.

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

### Analysis Code

To better understand the behavior of `static` and `final` modifiers, additional output was added to the methods.

```java
public static void brake() {
    System.out.println("The vehicle is braking");
    System.out.println("Brand: " + Car.brand);
    System.out.println("Model: " + Car.model);

    // Static methods cannot directly access instance attributes.
    // System.out.println("Power: " + this.power);
}

public void accelerate() {
    System.out.println("The vehicle is accelerating");
    System.out.println("Brand: " + Car.brand);
    System.out.println("Model: " + Car.model);
    System.out.println("Power: " + this.power);
}
```

The methods display the values of the attributes to observe their behavior. Since `brand` and `model` are declared as
`static`, they belong to the class rather than to a specific object and are therefore accessed through `Car`.

### Test Code

```java
System.out.println("\n--- First object information ---\n");
car1.accelerate();

Car car2 = new Car("i10", 200);

System.out.println("\n--- First object information (again) ---\n");
car1.accelerate();

System.out.println("\n--- Second object information ---\n");
car2.accelerate();
```

Two `Car` objects are created in the application, producing the following output:

```text
Program Started:

The vehicle is braking
Brand: Hyundai
Model: null

--- First object information ---

The vehicle is accelerating
Brand: Hyundai
Model: i30
Power: 120

--- First object information (again) ---

The vehicle is accelerating
Brand: Hyundai
Model: i10
Power: 120

--- Second object information ---

The vehicle is accelerating
Brand: Hyundai
Model: i10
Power: 200
```

### Results

The output demonstrates the behavior of each modifier:

- `brand` is declared as `static final`, so it belongs to the class and cannot be modified after initialization.
- `model` is declared as `static`, meaning all instances share the same value.
- `power` is declared as `final`, meaning each object must receive its value during construction and it cannot be
  reassigned afterwards.

When the second object is created with the model `"i10"`, the model of the first object also appears as `"i10"`. This
occurs because both objects share the same static field.

On the other hand, the power values remain independent:

```text
car1 -> Power: 120
car2 -> Power: 200
```

because `power` is an instance attribute, not a static one.

### Conclusions

This exercise demonstrates that:

- `static` attributes belong to the class and are shared by all instances.
- `final` attributes can only be assigned once.
- `static final` attributes behave as constants shared by every object of the class.
- Static methods can be invoked without creating an object.
- Non-static methods require an instance of the class.
- Static methods cannot directly access instance attributes because they are not associated with a specific object.

## Level 2 - Exercise 1 - Phone

### Objective

Practice combining class inheritance with interface implementation.

The exercise demonstrates how a class can inherit attributes and behaviors from a parent class while also implementing
multiple interfaces to provide additional functionality. The `Smartphone` class extends `Phone` and implements both
`Camera` and `Clock`.

This exercise shows how it's possible to create functionalities aside from the ones shown on classes, as Java doesn't
allow multiple class inheritance BUT allows multple interfaces implementations.

## Level 3 - Exercise 1 - Sports Newsroom

### Description

This exercise implements a sports newsroom management system using object-oriented programming principles.

### Concepts Practiced

- Inheritance and polymorphism
- Abstract classes and method overriding
- Static and final attributes
- Object composition
- Collections management
- Menu-driven console applications

### Features

- Create and manage journalists.
- Add and remove news articles.
- Display all articles written by a journalist.
- Calculate article score according to sport-specific rules.
- Calculate article price according to sport-specific rules.

### Class Structure

- `Journalist`
- `News` (abstract)

    - `FootballNews`
    - `BasketballNews`
    - `TennisNews`
    - `F1News`
    - `MotorcyclingNews`

- `Main`

### Key Learnings

This exercise demonstrates how inheritance and polymorphism can be used to model different types of news while sharing common behavior through a common abstract base class.

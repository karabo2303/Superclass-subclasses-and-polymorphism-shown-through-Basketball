# Superclass-subclasses-and-polymorphism-shown-through-Basketball
BASKETBALL PLAYERS: INHERITANCE AND POLYMORPHISM IN JAVA

PURPOSE
This program models basketball players to demonstrate class design, inheritance and polymorphism.

CLASSES
BasketballPlayer (abstract superclass)
  Stores name, age and height, with a constructor, accessors, mutators and toString().
  Declares the abstract method playStyle() and compares players by age.

PointGuard (subclass)
  Adds assists per game and describes how a point guard plays.

Center (subclass)
  Adds blocks per game and describes how a center plays.

BasketballTest (test program)
  Creates 10 players, each randomly a PointGuard or a Center.

OOP CONCEPTS
Encapsulation: fields are private and reached through accessors and mutators.
Inheritance: both subclasses extend BasketballPlayer and call super() to set the shared fields.
Abstraction: BasketballPlayer cannot be created directly, and each subclass must implement playStyle().
Polymorphism: one BasketballPlayer array holds both types, and Java runs the correct playStyle() and toString() for each object at run time.
toString(): called explicitly with player.toString() and implicitly with System.out.println(player).

SORTING
Arrays.sort() uses compareTo() to order players from youngest to oldest. The program then prints a time complexity of O(n log n) for the sort.

HOW TO RUN
  javac *.java
  java BasketballTest

Player details are random, so the output changes each time.

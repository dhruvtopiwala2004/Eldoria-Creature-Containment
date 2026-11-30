# Journal

## Phase 1

Creating a shared Creature superclass allows different
creatures to reuse common attributes and methods.
This reduces duplicate code and makes the program
easier to maintain and expand.

## Phase 2

A Dragon IS-A Creature because it extends the Creature
class. Inheritance allows subclasses to reuse common
attributes and methods without duplicating code.
Each subclass overrides react() to provide its own behavior.

## Phase 3

Polymorphism allows different creature types to be stored
in a single array and processed using one loop.
Each creature executes its own react() method.
New creature types can be added without changing the loop.

## Phase 4

A final method prevents subclasses from overriding
important functionality. This maintains consistent
behavior and prevents developers from accidentally
changing important containment protocols.
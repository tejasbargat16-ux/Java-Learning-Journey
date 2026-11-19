# ☕ Java Day 21 — Enums & Inner Classes

Welcome to Day 21 of my Java Learning Journey!

Today, I explored Java Enumerations (**Enums**) and **Inner Classes** (Nested Classes), mastering how to represent fixed sets of constants with rich behavior, implement finite state machines, and organize tightly coupled classes.

## 🎯 Learning Objectives

- Understand the internal mechanics of Java enums as specialized class types.
- Add fields, private constructors, and business methods to enum constants (`Size.java`).
- Implement constant-specific class bodies and abstract enum methods (`DrinkType.java`, `Operation.java`).
- Model finite state machine transitions and lifecycle states using enums (`OrderStatus.java`).
- Utilize high-performance specialized collections: `EnumSet` (bit-vector efficiency) and `EnumMap` (array-indexed lookups).
- Differentiate and implement the 4 types of nested classes:
  1. Static Nested Classes
  2. Member Inner Classes (Non-static)
  3. Local Classes (inside methods)
  4. Anonymous Inner Classes (and lambda migration)
- Build a Coffee Shop ordering system combining enums, state machines, and specialized collections.

## 📚 Topics Covered

| Topic | Description |
|---|---|
| Enum Basics | Fixed constant sets, `values()`, `name()`, `ordinal()`, `valueOf()`, `compareTo()` |
| Enum Fields & Methods | Encapsulating prices, labels, and computed properties inside constants |
| Constant-Specific Bodies | Abstract enum methods overridden individually per constant |
| Enum State Machine | Modeling lifecycle states and enforcing valid state transitions |
| EnumSet & EnumMap | High-performance, memory-efficient collection implementations for enums |
| Static Nested Classes | Nested classes that do not require an outer class instance |
| Member Inner Classes | Non-static inner classes bound to an enclosing instance with direct access to private members |
| Local & Anonymous Classes | Method-scoped classes and single-use inline class definitions |

## 📂 Programs

1. `Priority.java` — Basic 4-level task priority enum (`LOW`, `MEDIUM`, `HIGH`, `CRITICAL`).
2. `Size.java` — Drink sizes with fluid ounces, price, tax calculations, and custom `toString()`.
3. `DrinkType.java` — Enum with constant-specific `prepare()` recipes and caffeine indicator.
4. `Operation.java` — Arithmetic calculator enum with symbols, lambda operators, and lookup helpers.
5. `OrderStatus.java` — Order lifecycle state machine enforcing valid transition rules.
6. `Order.java` — Order data model tracking items, state progression, and total price calculation.
7. `EnumBasics.java` — Core enum methods: `values()`, `valueOf()`, ordinal comparison, and sorting.
8. `EnumAdvanced.java` — Advanced patterns: symbol lookup, transition validation, `EnumSet`, and `EnumMap`.
9. `InnerClassDemo.java` — Comprehensive walkthrough of static nested, member inner, local, and anonymous classes.
10. `CoffeeShopApp.java` — Interactive console mini-project managing orders and coffee menus.
11. `PracticeSolutions.java` — Solutions for 5 practical problems covering pricing, state machines, and enum collections.

## 📝 Practice Problems (Solved in `PracticeSolutions.java`)

- **P1:** Iterating and formatting drink category recipes using `DrinkType.values()`.
- **P2:** Stream-based size pricing and tax calculation using `Size` enum methods.
- **P3:** Safe expression calculation and division-by-zero handling with `Operation.apply()`.
- **P4:** Validating allowed vs blocked order state transitions sequentially.
- **P5:** Fast set membership filtering and inventory stock management with `EnumSet` and `EnumMap`.

## 🚀 Mini Project: Coffee Shop Ordering System

A coffee shop management console application that demonstrates:
- Drink size and price calculations including local taxes.
- Drink preparation instructions tied to `DrinkType` recipes.
- Order lifecycle management tracking transitions (`PLACED` &rarr; `PREPARING` &rarr; `READY` &rarr; `DELIVERED`).
- Cancellation rules preventing invalid operations on terminal states.
- System-wide drink registry and recipe lookups using `EnumSet.allOf()` and `EnumMap`.

## ▶️ Compile and Run

Compile all Java programs:
```bash
javac *.java
```

Run the coffee shop mini-project:
```bash
java CoffeeShopApp
```

Run any demo:
```bash
java EnumBasics
java EnumAdvanced
java InnerClassDemo
java PracticeSolutions
```

## 🧠 Key Takeaways

- **Enums are Classes:** Every enum constant is `public static final`, and enum constructors are implicitly `private`.
- **`==` vs `equals()`:** You can safely compare enum constants with `==` since only one instance of each constant exists in memory.
- **Constant-Specific Behaviour:** When behavior differs per constant, define an `abstract` method in the enum and override it inside each constant's body rather than using large `switch` statements.
- **`EnumSet` and `EnumMap`:** Always prefer `EnumSet` over `HashSet` and `EnumMap` over `HashMap` for enum keys; they are implemented internally as compact bit vectors and arrays, giving maximal performance.
- **Inner Class Instance Reference:** A non-static inner class holds an implicit reference to its enclosing outer instance (`OuterClass.this`), whereas a `static` nested class does not.

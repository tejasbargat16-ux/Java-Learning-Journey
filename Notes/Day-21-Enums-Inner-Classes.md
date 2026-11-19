# ☕ Day 21 — Enums & Inner Classes

## 🎯 Concept
Java **Enumerations (Enums)** are a special type of class representing a fixed, type-safe set of constants. Unlike raw integers or strings, enums can have fields, constructors, methods, and constant-specific logic. **Inner Classes** (nested classes) allow logically grouping classes that are only used in one place, increasing encapsulation and making code more readable and maintainable.

## 🧠 Key Points
- **Enum Mechanics:**
  - Enums implicitly extend `java.lang.Enum<E>` (cannot extend other classes, but can implement interfaces).
  - Every constant is `public static final`.
  - Enum constructors are implicitly `private`; you cannot call them with `new`.
  - Built-in methods: `name()`, `ordinal()` (zero-based position), `values()` (returns array of all constants), `valueOf(String)`.
  - Can be compared with `==` (null-safe and identity-safe) or `equals()`.
- **Constant-Specific Methods:** Enums can declare `abstract` methods that each constant must override individually, avoiding fragile `switch` statements.
- **`EnumSet` & `EnumMap`:** High-performance, memory-efficient collection classes optimized specifically for enum keys:
  - `EnumSet`: Backed by a bit vector (`long` bitmask); faster than `HashSet`.
  - `EnumMap`: Backed by an array indexed by `ordinal()`; faster than `HashMap`.
- **Inner Classes Breakdown:**
  1. *Static Nested Class:* Declared `static` inside an outer class. Does not hold a reference to the outer instance. Instantiated as `new Outer.StaticNested()`.
  2. *Member Inner Class:* Non-static class inside an outer class. Holds an implicit reference to the outer instance (`Outer.this`). Instantiated as `outer.new Inner()`.
  3. *Local Class:* Defined inside a method block. Can only access `final` or `effectively final` local variables.
  4. *Anonymous Inner Class:* An inline, unnamed subclass or interface implementation for one-time use (frequently replaced by lambdas).

## 💻 Code Example
```java
// Enum with fields, constructor, and constant-specific logic
public enum Operation {
    ADD("+") {
        public double apply(double a, double b) { return a + b; }
    },
    MULTIPLY("*") {
        public double apply(double a, double b) { return a * b; }
    };

    private final String symbol;

    Operation(String symbol) {
        this.symbol = symbol;
    }

    public abstract double apply(double a, double b);

    public String getSymbol() { return symbol; }
}

// Inner classes demonstration
public class Outer {
    private String secret = "OuterData";

    // Member Inner Class: accesses private outer fields directly
    class Inner {
        void reveal() {
            System.out.println("Inner accessed: " + secret);
        }
    }
}
```
*(from `Operation.java` & `InnerClassDemo.java`)*

## 🧪 Programs Written
| File | What it does |
|---|---|
| `Priority.java` | Simple 4-level constant priority enumeration |
| `Size.java` | Enum with size pricing, fluid ounces, and tax calculation logic |
| `DrinkType.java` | Enum with constant-specific prepare() recipes and caffeine properties |
| `Operation.java` | Arithmetic calculator enum implementing lambda-based binary operations |
| `OrderStatus.java` | Lifecycle state machine defining permitted transition rules |
| `Order.java` | Coffee shop order model tracking items, transitions, and billing |
| `EnumBasics.java` | Demonstrates values(), valueOf(), ordinal(), switch, and sorting |
| `EnumAdvanced.java` | Symbol lookup, state machine simulation, EnumSet, and EnumMap |
| `InnerClassDemo.java` | Walkthrough of static nested, member inner, local, and anonymous classes |
| `CoffeeShopApp.java` | Mini-project: Interactive coffee shop ordering console application |
| `PracticeSolutions.java` | 5 practice solutions for enum pricing, math, and collections |

## ⚠️ Common Mistakes
- Relying on `ordinal()` for database persistence or business logic (changing the order of constants in the file shifts all ordinal values and corrupts saved data).
- Trying to declare `public` or `protected` constructors in an enum (triggers a compiler error; enum constructors are strictly private).
- Trying to instantiate an inner non-static class without an outer class instance (`new Outer.Inner()` fails; requires `outer.new Inner()`).
- Memory leaks caused by non-static inner classes holding hidden references to their outer class, preventing garbage collection.
- Mutating non-final local variables from inside a local or anonymous inner class (local variables accessed must be `effectively final`).

## ❓ Interview Questions
- **Q: Can an enum extend a class or be extended?**  
  A: No. Every enum implicitly extends `java.lang.Enum` and is implicitly `final`, meaning it cannot extend another class or be subclassed. However, it can implement one or more interfaces.
- **Q: Why should you use `==` instead of `equals()` when comparing enum constants?**  
  A: Both work, but `==` provides compile-time type safety (comparing different enum types fails compilation) and avoids `NullPointerException` if the variable is null.
- **Q: What is the difference between a static nested class and a non-static inner class?**  
  A: A static nested class does not require an enclosing outer instance and can only access static members of the outer class. A non-static inner class is bound to an enclosing outer instance and has direct access to both static and instance members of the outer class.
- **Q: Why are `EnumSet` and `EnumMap` preferred over standard collections?**  
  A: Because the total number of enum constants is fixed and known at compile time, `EnumSet` is implemented as an extremely compact bitmask (often a single 64-bit `long`), and `EnumMap` uses a contiguous array indexed by `ordinal()`, yielding minimal memory overhead and near-zero CPU lookup time.

## 🔗 Practice Code
[📁 Day-21-Enums-Inner-Classes](../Day-21-Enums-Inner-Classes)

---
*🤖 Auto-generated note*

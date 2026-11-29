# Day 22 — Object Class, Wrapper Classes & Immutable Classes

Part of my **Java-Learning-Journey** (Java 8+).

## Topics Covered
- `Object` class: `toString()`, `equals()`, `hashCode()`, `getClass()`
- equals/hashCode contract and what breaks without it (HashSet/HashMap)
- Wrapper classes, autoboxing/unboxing, parsing, Integer cache
- Common traps: `==` on wrappers, null unboxing, `list.remove(int)` vs `remove(Object)`
- Immutable classes: final class, private final fields, defensive copies, `withX()` methods
- `java.util.Objects` helpers

## Files
| File | Description |
|---|---|
| PlainBook / Book / BrokenBook / ObjectMethodsDemo | equals, hashCode, toString demos |
| WrapperDemo.java | Wrapper classes and autoboxing |
| Course / ImmutableDemo | Immutable class with defensive copy |
| PracticeSolutions.java | 5 practice problems with solutions |
| Product / Cart / ShopApp | Mini-project: Product Catalog & Cart |

## How to Run
```bash
javac *.java
java ObjectMethodsDemo
java WrapperDemo
java ImmutableDemo
java PracticeSolutions
java ShopApp
```

## Key Takeaways
- Override `equals` and `hashCode` together, using the same fields.
- Equal objects must have equal hash codes.
- Compare wrappers with `equals()`, never `==`.
- Unboxing a null wrapper throws NullPointerException.
- Immutable = final class + private final fields + no setters + defensive copies.

## Mini-Project
**Product Catalog & Cart** — immutable Product, SKU-based equality, safe parsing, cart merging.

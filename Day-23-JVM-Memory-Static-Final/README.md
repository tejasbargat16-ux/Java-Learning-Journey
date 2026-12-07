# Day 23 — JVM Architecture, Memory, String Pool, GC & static/final

Part of my **Java-Learning-Journey** (Java 8+).

## Topics Covered
- JDK vs JRE vs JVM, JVM architecture (class loader, runtime data areas, execution engine)
- Stack vs Heap, pass-by-value, StackOverflowError / OutOfMemoryError
- String Pool, `intern()`, `==` vs `equals()`, compile-time constant folding
- Garbage Collection: reachability, generations, island of isolation, WeakReference
- `static` (variable, method, block), `final` (variable, method, class)
- Initialization order, method hiding vs overriding
- Singleton and utility class patterns

## Files
| File | Description |
|---|---|
| StringPoolDemo.java | String Pool, intern, concat behaviour |
| InitOrderDemo.java | Static/instance block order, lazy class init |
| StaticFinalDemo.java | static/final, method hiding |
| MemoryDemo.java | Stack/heap, pass-by-value, StackOverflowError |
| GcDemo.java | GC eligibility with WeakReference |
| PracticeSolutions.java | 5 practice problems with solutions |
| CollegeConfig / IdCard / CardRegistry / IdCardApp | Mini-project: College ID Card Generator |

## How to Run
```bash
javac *.java
java StringPoolDemo
java InitOrderDemo
java StaticFinalDemo
java MemoryDemo
java GcDemo
java PracticeSolutions
java IdCardApp
```

## Key Takeaways
- Objects live on the heap; references and primitives live on the stack.
- Java is always pass-by-value (object references are copied).
- Use `equals()` for content; `==` only for reference identity.
- GC works on reachability, not reference counting; `System.gc()` is only a hint.
- Static methods are hidden, not overridden.
- `final` reference does not make the object immutable.

## Mini-Project
**College ID Card Generator** — static counter, lazy static block, singleton registry, immutable cards, interned branch names.

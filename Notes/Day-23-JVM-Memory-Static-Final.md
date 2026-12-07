# ☕ Day 23 — JVM Memory Static Final

## 🎯 Concept
> ✍️ Write 2-3 lines in your own words about **JVM Memory Static Final**.

## 🧠 Key Points
- JDK vs JRE vs JVM, JVM architecture (class loader, runtime data areas, execution engine)
- Stack vs Heap, pass-by-value, StackOverflowError / OutOfMemoryError
- String Pool, intern(), == vs equals(), compile-time constant folding
- Garbage Collection: reachability, generations, island of isolation, WeakReference
- static (variable, method, block), final (variable, method, class)
- Initialization order, method hiding vs overriding
- Singleton and utility class patterns

**Spotted in your code:** Uses `if` / `else` decisions · Uses `for` loops · Uses arrays · Uses `StringBuilder` · Defines classes · Creates objects with `new` · Uses the `this` keyword · Uses `private` (encapsulation)

## 💻 Code Example
```java
public class InitOrderDemo {

    static class Parent {
        static { System.out.println("   Parent static block"); }
        { System.out.println("   Parent instance block"); }
        Parent() { System.out.println("   Parent constructor"); }
    }

    static class Child extends Parent {
        static { System.out.println("   Child static block"); }
        { System.out.println("   Child instance block"); }
        Child() { System.out.println("   Child constructor"); }
    }

    static class Lazy {
        static final int CONSTANT = 100;                      // compile-time constant
        static final int COMPUTED = Integer.parseInt("200");  // runtime value
        static { System.out.println("   Lazy static block runs"); }
    }

    public static void main(String[] args) {
        System.out.println("1. Creating first Child:");
        new Child();
        System.out.println("2. Creating second Child:");
        new Child();
        System.out.println("3. Accessing Lazy.CONSTANT = " + Lazy.CONSTANT);
        System.out.println("4. Accessing Lazy.COMPUTED:");
        System.out.println("   value = " + Lazy.COMPUTED);
    }
}
```
*(from `InitOrderDemo.java`)*

## 🧪 Programs Written
| File | What it does |
|---|---|
| `CardRegistry.java` |  |
| `CollegeConfig.java` |  |
| `GcDemo.java` | GC eligibility with WeakReference |
| `IdCard.java` |  |
| `IdCardApp.java` |  |
| `InitOrderDemo.java` | Static/instance block order, lazy class init |
| `MemoryDemo.java` | Stack/heap, pass-by-value, StackOverflowError |
| `PracticeSolutions.java` | 5 practice problems with solutions |
| `StaticFinalDemo.java` | static/final, method hiding |
| `StringPoolDemo.java` | String Pool, intern, concat behaviour |

## ⚠️ Common Mistakes
- ✍️ What errors did you hit today?

## ❓ Interview Questions
- **Q:** ✍️ ...
  **A:** ...

## 🔗 Practice Code
[📁 Day-23-JVM-Memory-Static-Final](../Day-23-JVM-Memory-Static-Final)

---
*🤖 Auto-generated template: fill the ✍️ parts yourself*

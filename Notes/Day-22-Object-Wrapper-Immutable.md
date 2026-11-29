# ☕ Day 22 — Object Wrapper Immutable

## 🎯 Concept
> ✍️ Write 2-3 lines in your own words about **Object Wrapper Immutable**.

## 🧠 Key Points
- Object class: toString(), equals(), hashCode(), getClass()
- equals/hashCode contract and what breaks without it (HashSet/HashMap)
- Wrapper classes, autoboxing/unboxing, parsing, Integer cache
- Common traps: == on wrappers, null unboxing, list.remove(int) vs remove(Object)
- Immutable classes: final class, private final fields, defensive copies, withX() methods
- java.util.Objects helpers

**Spotted in your code:** Uses `if` / `else` decisions · Uses `for` loops · Uses arrays · Uses `StringBuilder` · Defines classes · Creates objects with `new` · Uses the `this` keyword · Uses `private` (encapsulation)

## 💻 Code Example
```java
import java.util.*;

public class ImmutableDemo {
    public static void main(String[] args) {
        String s = "Java";
        String t = s.concat(" 8");
        System.out.println("1. s = " + s + ", t = " + t);
        s.toUpperCase();   // result ignore kiya
        System.out.println("   after s.toUpperCase() (result ignored): " + s);

        List<String> source = new ArrayList<>(Arrays.asList("OOP", "Collections"));
        Course c1 = new Course("Java", source);
        source.add("Streams");   // bahar se change
        System.out.println("2. c1 after changing source list: " + c1);

        try {
            c1.getTopics().add("Hack");
        } catch (UnsupportedOperationException ex) {
            System.out.println("3. getTopics().add -> UnsupportedOperationException");
        }

        Course c2 = c1.withTopic("Streams");
        System.out.println("4. c1 (unchanged): " + c1);
        System.out.println("   c2 (new object): " + c2);
        System.out.println("   c1 == c2: " + (c1 == c2));

        StringBuilder sb = new StringBuilder("Java");
        sb.append(" 8");
        System.out.println("5. StringBuilder is mutable: " + sb);

        final List<String> finalList = new ArrayList<>();
        finalList.add("still changeable");
        System.out.println("6. final reference, mutable object: " + finalList);
    }
}
```
*(from `ImmutableDemo.java`)*

## 🧪 Programs Written
| File | What it does |
|---|---|
| `Book.java` |  |
| `BrokenBook.java` |  |
| `Cart.java` |  |
| `Course.java` |  |
| `ImmutableDemo.java` |  |
| `ObjectMethodsDemo.java` |  |
| `PlainBook.java` |  |
| `PracticeSolutions.java` | 5 practice problems with solutions |
| `Product.java` |  |
| `ShopApp.java` |  |
| `WrapperDemo.java` | Wrapper classes and autoboxing |

## ⚠️ Common Mistakes
- ✍️ What errors did you hit today?

## ❓ Interview Questions
- **Q:** ✍️ ...
  **A:** ...

## 🔗 Practice Code
[📁 Day-22-Object-Wrapper-Immutable](../Day-22-Object-Wrapper-Immutable)

---
*🤖 Auto-generated template: fill the ✍️ parts yourself*

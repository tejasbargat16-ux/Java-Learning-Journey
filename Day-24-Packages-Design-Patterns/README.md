# Day 24 — Packages, Access Modifiers & Design Patterns

Part of my **Java-Learning-Journey** (Java 8+).

## Topics Covered
- Packages, `import`, `import static`, folder structure, `javac -d`, `java -cp`
- Access modifiers: private, default, protected, public
- Singleton (eager, double-checked locking, enum)
- Factory, Strategy (with lambdas), Observer
- Building and running an executable JAR

## Project Structure
```text
Java-Learning-Journey/
└── Day-24-Packages-Design-Patterns/
    ├── src/
    │   └── com/tejas/
    │       ├── access/
    │       │   ├── Vault.java
    │       │   ├── AccessDemo.java
    │       │   └── other/
    │       │       └── OtherAccessDemo.java
    │       ├── patterns/
    │       │   └── PatternsDemo.java
    │       ├── practice/
    │       │   └── PracticeSolutions.java
    │       └── hub/
    │           ├── model/Notification.java
    │           ├── channel/Channel.java
    │           ├── channel/ChannelFactory.java
    │           ├── core/NotificationHub.java
    │           └── app/HubApp.java
    └── README.md
```

## How to Run
```bash
mkdir -p out
javac -d out $(find src -name "*.java")
java -cp out com.tejas.access.AccessDemo
java -cp out com.tejas.access.other.OtherAccessDemo
java -cp out com.tejas.patterns.PatternsDemo
java -cp out com.tejas.practice.PracticeSolutions
java -cp out com.tejas.hub.app.HubApp
```

## Key Takeaways
- Start with `private`; widen access only when needed.
- Package declaration must match the folder structure.
- Singleton: private constructor + static accessor; use `volatile` with double-checked locking, or an enum.
- Factory hides object creation; Strategy swaps algorithms at runtime; Observer notifies subscribers.
- Lambdas make Strategy and Observer very concise.

## Mini-Project
**Smart Notification Hub** — Singleton hub, Factory for channels, Strategy for formatting, Observer for delivery events.

## Output
![Day 24 Output](assets/Day-24-Packages-Design-Patterns.png)

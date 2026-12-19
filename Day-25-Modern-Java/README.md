# Day 25 — Modern Java

Part of my **Java-Learning-Journey** (Java 25).

## Topics Covered
- `var` — local variable type inference (restrictions on initializer / `null`)
- Text blocks (`"""`) and `String::formatted`
- Switch expressions (arrow rules, multiple cases, `yield`, exhaustive enum coverage)
- String methods: `isBlank()`, `strip()`, `repeat()`, `lines()`
- Records: compact constructors, normalization, static factories, local records, value equality
- Sealed interfaces and sealed classes (`permits`, `final`, `non-sealed`)
- Pattern matching for `instanceof`
- Stream API: `Collectors.groupingBy`, `Stream::toList`, `Optional::isEmpty`, `ifPresentOrElse`
- `List.of` / `Map.of` immutability (`UnsupportedOperationException`)
- Sealed `Transaction` hierarchy (Deposit / Withdrawal / Transfer) with record validation
- Smart Wallet mini-app: statement generation, read-only history, safety checks

## Project Structure
```text
Java-Learning-Journey/
└── Day-25-Modern-Java/
    ├── out/
    │   └── com/tejas/modern/{practice,wallet}/*.class
    ├── src/
    │   └── com/tejas/modern/
    │       ├── practice/
    │       │   └── PracticeSolutions.java        (switch, records, sealed Result, sql text block, var + streams)
    │       ├── wallet/
    │       │   ├── Transaction.java              (sealed interface + record variants)
    │       │   ├── Wallet.java                   (pattern matching instanceof, read-only history)
    │       │   └── WalletApp.java                (smart wallet demo)
    │       ├── RecordDemo.java                   (records, compact ctor, local record)
    │       ├── SealedDemo.java                   (sealed Shape/Vehicle, instanceof pattern)
    │       ├── SwitchTextBlockDemo.java          (switch expressions, text blocks)
    │       └── VarAndStringDemo.java             (var, strings, Optional, Stream.toList)
    └── README.md
```

## Code Flow and Architecture

Choose one of six `main()` methods to run. The four demos and five practice exercises run independently of the wallet. Only the wallet application splits its logic across multiple source files.

```mermaid
flowchart TD
    Start["Choose an entry point"] --> D["Standalone demos"]
    D --> V["VarAndStringDemo"]
    D --> S["SwitchTextBlockDemo"]
    D --> R["RecordDemo"]
    D --> H["SealedDemo"]
    Start --> P["PracticeSolutions"]
    Start --> A["WalletApp"]
    A -->|creates records| T["Transaction"]
    A -->|calls apply| W["Wallet"]
    W -->|reads amount and type| T
```

### Standalone demos

Each row follows one `main()` method from top to bottom. Click a filename to read the source.

| Source | Execution flow |
| --- | --- |
| [VarAndStringDemo.java](src/com/tejas/modern/VarAndStringDemo.java) | Declare locals with `var` → print runtime class names with `typeOf()` → greet each name → test string methods → create a list and map → catch the failed `nums.add(9)` → filter even numbers to `[8]` → run the empty branch of `ifPresentOrElse()`. |
| [SwitchTextBlockDemo.java](src/com/tejas/modern/SwitchTextBlockDemo.java) | Classify days with `dayType()` → calculate month lengths with `daysInMonth()` → map scores with `grade()` → use `describe()` to switch on the remainder modulo 3 → print a JSON text block → call `grade(85)` again to format the report card. |
| [RecordDemo.java](src/com/tejas/modern/RecordDemo.java) | Compare two equal `Point` records → keep one in a `HashSet` → parse a student with `Student.of()` → validate marks and strip the name in the constructor → print the grade → catch invalid marks of 150 → call `Book.describe()` → sort students by descending marks → print local `Pair` records. |
| [SealedDemo.java](src/com/tejas/modern/SealedDemo.java) | Match each `Shape` with `instanceof` in `area()` → print circle, rectangle and triangle areas → match a string longer than five characters and uppercase it → sum `wheels()` across four vehicles → inspect `Shape` with `isSealed()` and `getPermittedSubclasses()`. |

#### VarAndStringDemo.java

```mermaid
flowchart TD
    A["main() declares local variables with var"] --> B["Print the class names returned by typeOf()"]
    B --> C["Greet Aarav and Diya"]
    C --> D["Compare isBlank() and isEmpty(), then run strip(), repeat() and lines()"]
    D --> E["Create List.of and Map.of"]
    E --> F["Try nums.add(9)"]
    F --> G["Catch UnsupportedOperationException"]
    G --> H["Filter even numbers and collect [8]"]
    H --> I["Optional.empty() selects the fallback in ifPresentOrElse()"]
    I --> J["Print 'nothing there'"]
```

#### SwitchTextBlockDemo.java

```mermaid
flowchart TD
    A["main()"] --> B["dayType() classifies SAT and WED"]
    B --> C["daysInMonth() checks the month and leap flag"]
    C --> D["grade() switches on marks divided by 10"]
    D --> E{"describe() for 9, 10 and 11: remainder modulo 3?"}
    E -->|0| F["Return divisible by 3"]
    E -->|1| G["Build a message and yield it"]
    E -->|2| H["Return remainder 2"]
    F --> I["Print all three descriptions"]
    G --> I
    H --> I
    I --> J["Print the JSON text block"]
    J --> K["Format the card with Aarav, 85 and grade B"]
```

#### RecordDemo.java

```mermaid
flowchart TD
    A["main() compares two Point records"] --> B["HashSet keeps one equal point"]
    B --> C["Student.of() parses Aarav and 85"]
    C --> D["Validate name and marks, then strip the name"]
    D --> E["Print Aarav's grade A"]
    E --> F["Try creating Diya with 150 marks"]
    F --> G["Catch IllegalArgumentException and print the error"]
    G --> H["Call Book.describe() through Describable"]
    H --> I["Sort by descending marks and print Meera, Aarav, Kabir"]
    I --> J["Create and print local Pair records"]
```

#### SealedDemo.java

```mermaid
flowchart TD
    A["main() creates three shapes"] --> B{"Another shape?"}
    B -->|Yes| C{"Which type does area() match?"}
    C -->|Circle| D["π × radius²"]
    C -->|Rectangle| E["width × height"]
    C -->|Triangle| F["base × height ÷ 2"]
    D --> G["Print area to two decimal places"]
    E --> G
    F --> G
    G --> B
    B -->|No| H["Match the sample string and print it in uppercase"]
    H --> I["Sum wheels() for Car, Bike, Truck and MiniTruck"]
    I --> J["Print 16 wheels and inspect the permitted Shape types"]
```

Two details explain the sample output below.

- **Grades differ by demo.** In `SwitchTextBlockDemo`, 85 divided by 10 gives 8, which maps to B. In `RecordDemo`, `Student.grade()` awards A starting at 85.
- **Four vehicles contribute 16 wheels.** `Vehicle` permits three direct subclasses. The non-sealed `Truck` allows `MiniTruck` to extend it and override `wheels()`, giving 4 + 2 + 6 + 4.

### Practice exercises

[PracticeSolutions.java](src/com/tejas/modern/practice/PracticeSolutions.java) runs five examples in order. Each uses its own inputs.

| Step | Input and processing | Result |
| --- | --- | --- |
| P1 | `quarter()` switches on months 2, 5, 8 and 11. Months outside 1–12 throw `IllegalArgumentException`. | `Q1 Q2 Q3 Q4` |
| P2 | Group five `Employee` records by department and sum salaries in a `TreeMap`. | Finance 65000, HR 95000, IT 135000 |
| P3 | Insert `students` and `60` into a SQL text block with `formatted()`. | Prints the query without executing it. |
| P4 | `divide(10, 2)` returns `Ok(5)`. A zero divisor in `divide(1, 0)` returns `Err`. `describe()` matches each result. | `OK 5` and `ERROR Division by zero` |
| P5 | Keep words longer than three characters → uppercase them → collect with `toList()`. | `[JAVA, POWERFUL]` |

#### PracticeSolutions.java

```mermaid
flowchart TD
    A["main()"] --> B["P1 · Map four months to quarters"]
    B --> C["P2 · Group employees by department and sum salaries"]
    C --> D["P3 · Format and print the SQL text block"]
    D --> E{"P4 · Is the divisor zero?"}
    E -->|No, for 10 / 2| F["Return Ok with value 5"]
    E -->|Yes, for 1 / 0| G["Return Err with a division by zero message"]
    F --> H["describe() formats each result"]
    G --> H
    H --> I["Print both results"]
    I --> J["P5 · Keep words longer than three characters"]
    J --> K["Uppercase and collect JAVA and POWERFUL"]
```

### Smart Wallet

1. [WalletApp.java](src/com/tejas/modern/wallet/WalletApp.java) creates Tejas's wallet with 1000 and builds a list of five transactions before processing any of them.
2. [Transaction.java](src/com/tejas/modern/wallet/Transaction.java) defines the sealed interface and its three record types. Each constructor calls `checkPositive()`. An amount of zero or less throws `IllegalArgumentException` before the record can reach the wallet.
3. [Wallet.java](src/com/tejas/modern/wallet/Wallet.java) owns the balance and history. For each record, `WalletApp` calls `apply()` and prints the returned message.

#### WalletApp.java

```mermaid
flowchart TD
    A["main() opens a wallet with 1000"] --> B["Construct five transaction records"]
    B --> C["Print opening balance"]
    C --> D{"Another transaction?"}
    D -->|Yes| E["Call wallet.apply(t)"]
    E --> F["Print success or decline message"]
    F --> D
    D -->|No| G["Print wallet.statement()"]
    G --> H["Group successful transactions by type and sum amounts"]
    H --> I["Find and print the largest successful transaction"]
    I --> J["Check record equality, read-only history and invalid amounts"]
```

#### Transaction.java

```mermaid
flowchart TD
    A["Deposit(amount, source)"] --> D["Transaction.checkPositive(amount)"]
    B["Withdrawal(amount, reason)"] --> D
    C["Transfer(amount, toAccount)"] --> D
    D --> E{"Is the amount positive?"}
    E -->|Yes| F["Finish constructing the record"]
    F --> G["Caller receives a Transaction with amount()"]
    E -->|No| H["Throw IllegalArgumentException before construction completes"]
```

#### Wallet.java

```mermaid
flowchart TD
    A["Wallet.apply(t)"] --> B{"Which record matches?"}
    B -->|Deposit| C["Add amount to balance"]
    B -->|Withdrawal or Transfer| D{"Amount exceeds balance?"}
    D -->|Yes| E["Return declined message"]
    D -->|No| F["Subtract amount from balance"]
    C --> G["Append transaction to history"]
    F --> G
    G --> H["Return success message"]
```

#### Balance and history after each call

| Transaction | Balance calculation | History size |
| --- | ---: | ---: |
| Scholarship deposit | 1000 + 500 = 1500 | 1 |
| Books withdrawal | 1500 − 200 = 1300 | 2 |
| Transfer to ACC-42 | 1300 − 300 = 1000 | 3 |
| Laptop withdrawal | 2000 exceeds 1000, so the balance stays at 1000 | 3 |
| Freelance deposit | 1000 + 150 = **1150** | **4** |

After the loop, `statement()` formats the owner, balance and successful transaction count. `getHistory()` returns a read-only snapshot via `List.copyOf()`. `WalletApp` uses that history to sum amounts by type and find the largest successful transaction, the **500 scholarship deposit**.

The final checks compare two deposits by value, attempt to modify the snapshot and try to construct a deposit of −50. The app catches both exceptions and prints their messages.

## How to Run
```bash
javac -d out $(find src -name "*.java")
java -cp out com.tejas.modern.SwitchTextBlockDemo
java -cp out com.tejas.modern.SealedDemo
java -cp out com.tejas.modern.RecordDemo
java -cp out com.tejas.modern.VarAndStringDemo
java -cp out com.tejas.modern.practice.PracticeSolutions
java -cp out com.tejas.modern.wallet.WalletApp
```

## Sample Output

**VarAndStringDemo**
```
1. var types: Integer, Double, String, ArrayList
   hello Aarav
   hello Diya
2. isBlank(3 spaces) : true (isEmpty: false)
   strip() : [hi]
   repeat(3) : ababab
   lines(): line1
   lines(): line2
   lines(): line3
3. List.of: [5, 3, 8, 1], Map.of: {Aarav=20}
   List.of is immutable -> UnsupportedOperationException
4. Stream.toList(): [8]
   Optional.isEmpty(): true
   ifPresentOrElse: nothing there
```

**SwitchTextBlockDemo**
```
1. dayType: SAT=Weekend, WED=Weekday
2. daysInMonth: Feb(leap)=29, Feb=28, Apr=30, Jan=31
3. grades: 95=A, 85=B, 72=C, 45=D, 30=F
4. yield: divisible by 3 | remainder 1 (block with yield) | remainder 2
5. Text block (JSON): {
  "name": "Tejas",
  "course": "Java",
  "day": 25
}
6. formatted(): Name : Aarav / Marks : 85 / Grade : B
```

**RecordDemo**
```
1. toString : Point[x=3, y=4]
   x() = 3, y() = 4
2. equals : true, == : false   hashCode equal: true   HashSet size: 1
3. Student[name=Aarav, marks=85] grade=A
4. Error: Marks must be 0-100
5. Effective Java (416 pages)
6. Sorted by marks desc: [Meera, Aarav, Kabir]
7. Local record: [Pair[key=a, value=1], Pair[key=b, value=2]]
```

**SealedDemo**
```
1. Areas: Circle[radius=1.0] -> area 3.14
          Rectangle[width=2.0, height=3.0] -> area 6.00
          Triangle[base=4.0, height=5.0] -> area 10.00
2. String of length 13: HELLO JAVA 17
3. Total wheels: 16
4. Shape.isSealed(): true   permitted: [Circle, Rectangle, Triangle]
```

**PracticeSolutions**
```
P1: Q1 Q2 Q3 Q4
P2: {Finance=65000, HR=95000, IT=135000}
P3: SELECT name, marks FROM students WHERE marks > 60 ORDER BY marks DESC;
P4: OK 5 | ERROR Division by zero
P5: [JAVA, POWERFUL]
```

**WalletApp** (Smart Wallet)
```
===== SMART WALLET =====
Opening balance: 1000

--- Processing ---
Deposited 500 from Scholarship
Withdrew 200 for Books
Transferred 300 to ACC-42
DECLINED: insufficient balance (needs 2000, has 1000)
Deposited 150 from Freelance

===== STATEMENT =====
Owner   : Tejas
Balance : 1150
Txns    : 4
=====================

--- Totals by type (successful only) ---
Deposit : 650
Transfer : 300
Withdrawal : 200
Biggest: Deposit[amount=500, source=Scholarship]

--- Safety checks ---
Records equal by value: true
History is read-only: UnsupportedOperationException
Validation: Amount must be positive
```

## Key Takeaways
- `var` infers the type from the initializer; `var x;` and `var y = null;` fail to compile.
- Text blocks preserve indentation; `.formatted(...)` injects values cleanly.
- Switch expressions are exhaustive; enums need no `default`, and `yield` returns from a block.
- Records give you `equals`/`hashCode`/`toString` by value; compact constructors validate & normalize input.
- Sealed types restrict which classes can extend/implement them — exhaustiveness is enforced by the compiler.
- Pattern matching (`instanceof` + type patterns) removes the need for manual casting.
- `List.of` / `Map.of` produce immutable collections — mutations throw `UnsupportedOperationException`.

## Mini-Project
**Smart Wallet** — Sealed `Transaction` hierarchy with record-level validation, `Wallet` applying deposits/withdrawals/transfers via pattern matching, read-only history, and grouped totals by transaction type.

# java-basics

Scratch space for Java lecture code during my Tufin QA pre-training. Firewall work lives separately in [tufin-firewall-rules](https://github.com/SheldonKimely/tufin-firewall-rules).

## Requirements

- JDK 21
- Maven 3.x

## Build and run

Build everything:

```
mvn compile
```

Run a class (replace the name with any class below):

```
java -cp target/classes loops.ForLoop
```

Or open the folder in IntelliJ IDEA and click the green run arrow next to `main`.

## Contents

| Package | Class | Topic |
|---|---|---|
| `variable` | `Students` | Variables: `String` and `int` |
| `control_statements` | `IfDemo` | `if` statement |
| `control_statements` | `IfElseIfElseDemo` | `if` / `else if` / `else` grading |
| `loops` | `ForLoop` | `for` loop from 1 to 10 |
| `arrays` | `ArrayDemo` | Arrays, `length` and index checks |
| `classes_objects` | `Employee` | Classes, objects and fields |
| `classes_objects` | `CompanyEmployee` | Constructors |
| `encapsulation` | `WifiNetwork`, `TestRunner` | `private` fields and a guarded `public` method |
| `CollectionDemo` | `ListDemo` | `ArrayList`: `add`, `get`, `remove`, looping |
| `org.example` | `StringEquality` | Why to use `equals()` instead of `==` for Strings |
| `org.example` | `Main` | Hello world |

## Notes

- Package names follow the lecture's naming (for example `CollectionDemo`), not the usual lowercase Java convention.
- `.idea/` and `target/` are ignored by Git, so only source files are committed.

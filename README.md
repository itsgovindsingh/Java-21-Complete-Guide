# Java 21 Complete Guide ☕
### Practical examples and notes by Govind Kr Singh

A hands-on repository for learning modern Java with small, focused examples. It uses **Java 21 (LTS)** and Maven.

> This repository is an educational guide. Examples are intentionally small so they can be read, run, and adapted.

## Topics covered

| Topic | Example |
|---|---|
| Records | Immutable data carriers |
| Pattern matching for `switch` | Type- and value-aware branching |
| Sealed classes | Restricting permitted subtypes |
| Virtual threads | Lightweight concurrent tasks |
| Sequenced collections | First and last elements |
| Streams | Filtering and transforming data |

## Requirements

- JDK 21
- Maven 3.9+
- Any Java IDE (IntelliJ IDEA, Eclipse, or VS Code)

Check your versions:

```bash
java -version
mvn -version
```

## Run the examples

```bash
git clone https://github.com/itsgovindsingh/Java-21-Complete-Guide.git
cd Java-21-Complete-Guide
mvn clean test
mvn exec:java
```

If you do not have the Maven exec plugin configured in your environment, run `com.govind.java21.Main` from your IDE, or use:

```bash
mvn package
java -cp target/classes com.govind.java21.Main
```

## Project structure

```text
src/
 ├── main/java/com/govind/java21/
 │    ├── Main.java
 │    ├── RecordsExample.java
 │    ├── PatternMatchingExample.java
 │    ├── SealedTypesExample.java
 │    ├── VirtualThreadsExample.java
 │    └── SequencedCollectionsExample.java
 └── test/java/com/govind/java21/
      └── RecordsExampleTest.java
```

## Example output

```text
Java 21 Complete Guide
Record: Developer[name=Govind, role=Java Backend Developer]
Switch result: Java developer
Sealed type: Circle area = 12.57
Sequenced collection first: Java
Virtual thread tasks completed: 5
```

## Author

**Govind Kr Singh** — Senior Software Engineer | Java Backend Developer

- Blog: https://itsgovindblog.blogspot.com/
- GitHub: https://github.com/itsgovindsingh
- LinkedIn: Add your exact public LinkedIn profile URL to your GitHub profile.

## Contributions

Suggestions and improvements are welcome. Open an issue or submit a pull request with a clear description of the change.

## License

No license has been selected yet. Unless a license is added, the default copyright rules apply.

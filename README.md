# Core Java Maven Project Guide

A practical reference for creating, building, testing, running, and packaging a Core Java application with Apache Maven—including key setup and runtime differences between **Java 17** and **Java 21**.

---

## 1. Prerequisites

Ensure the following tools are installed and available on your system `PATH`:

* **Java Development Kit (JDK):** Version 17 or 21 (`java -version` and `javac -version`)
* **Apache Maven:** Version 3.8+ (`mvn -version`)

---

## 2. Create a New Project from Scratch

Generate a standard Core Java skeleton using Maven's quickstart archetype:

**Windows (Command Prompt / PowerShell):**
```bat
mvn archetype:generate -DgroupId=com.example.app -DartifactId=core-java-app -DarchetypeArtifactId=maven-archetype-quickstart -DarchetypeVersion=1.5 -DinteractiveMode=false
```

**macOS / Linux (Bash / Zsh):**
```bash
mvn archetype:generate \
  -DgroupId=com.example.app \
  -DartifactId=core-java-app \
  -DarchetypeArtifactId=maven-archetype-quickstart \
  -DarchetypeVersion=1.5 \
  -DinteractiveMode=false
```

Navigate into the newly generated project directory:
```bash
cd core-java-app
```

---

## 3. Standard Project Structure

```text
core-java-app/
├── pom.xml                          # Maven build & dependency configuration
├── README.md                        # Project documentation
├── src/
│   ├── main/
│   │   ├── java/com/example/app/    # Application source code
│   │   └── resources/               # Config files (e.g., application.properties)
│   └── test/
│       └── java/com/example/app/    # Unit tests (JUnit 5)
└── target/                          # Auto-generated build output (ignored by Git)
```

---

## 4. Build, Test, Run & Package Commands

Run all commands from the project root directory (where `pom.xml` is located).

### Compile the Project
Compiles `src/main/java` into `target/classes`:
```bash
mvn clean compile
```

### Run Unit Tests
Executes JUnit tests in `src/test/java`:
```bash
mvn test
```

### Run the Application
Executes the `main` method directly via Maven:
```bash
mvn clean compile exec:java -Dexec.mainClass="com.example.app.Main"
```

To run without executing tests during packaging/verification:
```bash
mvn clean compile exec:java -Dexec.mainClass="com.example.app.Main" -DskipTests
```

### Package into a JAR File
Creates `target/core-java-app-1.0.0.jar`:
```bash
# With unit tests
mvn clean package

# Skipping unit tests
mvn clean package -DskipTests
```

Run the generated JAR:
```bash
# Standard JAR (specify main class)
java -cp target/core-java-app-1.0.0.jar com.example.app.Main

# Executable JAR (requires maven-jar-plugin mainClass configuration)
java -jar target/core-java-app-1.0.0.jar
```

---

## 5. Java 17 vs. Java 21 Differences

Both Java 17 and Java 21 are Long-Term Support (LTS) releases, but switching between them impacts compiler configuration, bytecode versions, and available standard library APIs.

| Feature / Aspect | Java 17 (LTS) | Java 21 (LTS) |
| :--- | :--- | :--- |
| **Maven Compiler Property** | `<maven.compiler.release>17</maven.compiler.release>` | `<maven.compiler.release>21</maven.compiler.release>` |
| **Bytecode Class File Version** | `61.0` | `65.0` |
| **Sequenced Collections** | Not available (use `.get(0)` / `.get(list.size() - 1)`) | Built-in (`list.getFirst()`, `list.getLast()`, `list.reversed()`) |
| **Pattern Matching for `switch`** | Preview feature (`--enable-preview` required) | Finalized and standard out of the box |
| **Record Patterns** | Not available | Finalized (deconstruct records directly in `instanceof` / `switch`) |
| **Virtual Threads (Project Loom)** | Not available (platform OS threads only) | Finalized (`Executors.newVirtualThreadPerTaskExecutor()`) |
| **String Templates** | Not available | Preview feature in 21 (later removed in Java 23) |

### Common Version Mismatch Error (`UnsupportedClassVersionError`)
If you see:
> `com/example/app/Main has been compiled by a more recent version of the Java Runtime (class file version 65.0), this version of the Java Runtime only recognizes class file versions up to 61.0`

* **Cause:** Your `target/` directory contains `.class` files compiled with **Java 21 (`65.0`)**, while your active runtime is **Java 17 (`61.0`)**.
* **Fix:** Set `<maven.compiler.release>17</maven.compiler.release>` in `pom.xml` and run **`mvn clean`** before recompiling so stale Java 21 bytecode is deleted.

---

## 6. Running Without Maven (`javac` / `java` / `jar`)

If Maven is unavailable in your environment, use standard JDK commands from the project root:

**Compile:**
```bash
mkdir -p out
javac -d out src/main/java/com/example/app/util/*.java src/main/java/com/example/app/model/*.java src/main/java/com/example/app/service/*.java src/main/java/com/example/app/Main.java
```

**Run:**
```bash
java -cp out com.example.app.Main
```

**Create Executable JAR:**
```bash
jar cfe core-java-app.jar com.example.app.Main -C out .
java -jar core-java-app.jar
```

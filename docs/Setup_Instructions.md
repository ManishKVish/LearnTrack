# Setup Instructions

## JDK Version

This project requires **JDK 17 or higher**.  
Recommended: JDK 17 (LTS) or JDK 21 (LTS).

To verify your installation:
```bash
java -version
javac -version
```

Expected output (example):
```
java version "17.0.10" 2024-01-16 LTS
javac 17.0.10
```

---

## Installing Java (JDK)

### Windows
1. Download JDK from https://adoptium.net or https://www.oracle.com/java/technologies/downloads/
2. Run the installer.
3. Add `JAVA_HOME` to your system environment variables pointing to the JDK folder.
4. Add `%JAVA_HOME%\bin` to your `PATH`.
5. Verify with `java -version` in Command Prompt.

### macOS
```bash
brew install --cask temurin@17
```
Or download directly from https://adoptium.net.

### Linux (Ubuntu/Debian)
```bash
sudo apt update
sudo apt install openjdk-17-jdk
```

---

## Hello World — Verify Setup

Create a file called `Hello.java`:

```java
public class Hello {
    public static void main(String[] args) {
        System.out.println("Hello, World!");
    }
}
```

Compile and run:
```bash
javac Hello.java
java Hello
```

Expected output:
```
Hello, World!
```

If this works, your Java environment is correctly configured.

---

## Compiling LearnTrack

From the `learntrack/` root:

```bash
# Collect all source files
find src -name "*.java" > sources.txt

# Compile into the out/ directory
mkdir -p out
javac -d out @sources.txt
```

## Running LearnTrack

```bash
java -cp out com.airtribe.learntrack.ui.Main
```

---

## IDE Setup (IntelliJ IDEA — Recommended)

1. Open IntelliJ IDEA → **File → Open** → select the `learntrack/` folder.
2. Right-click the `src/` folder → **Mark Directory as → Sources Root**.
3. Go to **File → Project Structure → Project** → set SDK to JDK 17.
4. Open `Main.java`, click the green ▶ button to run.

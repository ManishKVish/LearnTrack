# JVM Basics

## JDK vs JRE vs JVM

| Term | Full Form              | What it does                                                                 |
|------|------------------------|------------------------------------------------------------------------------|
| JVM  | Java Virtual Machine   | Executes Java bytecode. Each OS has its own JVM implementation.              |
| JRE  | Java Runtime Environment | Includes the JVM + standard libraries. Enough to *run* Java programs.     |
| JDK  | Java Development Kit   | Includes the JRE + compiler (`javac`) + tools. Needed to *write and compile* Java. |

**Analogy:**  
Think of JVM as an engine, JRE as the car (engine + body), and JDK as the full garage (car + tools to build the car).

---

## What is Bytecode?

When you write Java code and compile it with `javac`, the compiler does **not** produce native machine code for your specific processor. Instead it produces **bytecode** — a compact, platform-neutral instruction set stored in `.class` files.

The JVM on your machine then reads those `.class` files and interprets or JIT-compiles them into the actual machine instructions your CPU understands.

```
YourCode.java  →  [javac]  →  YourCode.class (bytecode)  →  [JVM]  →  Runs on CPU
```

---

## Write Once, Run Anywhere

This is Java's core promise. Because the bytecode is platform-neutral and every major operating system (Windows, macOS, Linux) has its own JVM, you compile your Java source code **once** and the same `.class` file runs on any machine that has a JVM installed — no recompilation needed.

For example, if you compile `LearnTrack` on a Windows laptop, you can take the generated `.class` files to a Linux server and run them there with `java -cp out com.airtribe.learntrack.ui.Main` without any changes. The JVM on Linux handles the translation to Linux-native instructions. This is what makes Java popular for cross-platform and server-side applications.

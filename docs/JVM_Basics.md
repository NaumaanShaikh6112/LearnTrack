# JVM Basics

## JDK vs JRE vs JVM
The **JVM (Java Virtual Machine)** is the runtime engine that executes compiled Java bytecode and manages memory (such as garbage collection) on a specific operating system. The **JRE (Java Runtime Environment)** bundles the JVM together with the standard Java class libraries needed to run Java applications.

The **JDK (Java Development Kit)** is the full development package used by programmers. It includes the JRE plus development tools such as the Java compiler (`javac`), debugger, and archiver (`jar`) needed to write, compile, and package Java programs.

## Bytecode
When you compile `.java` source files using `javac`, the compiler does not produce platform-specific machine code. Instead, it translates your Java code into **bytecode** stored in `.class` files.

Bytecode is an intermediate, compact instruction set designed specifically for the JVM. Because it is not tied to any single CPU architecture, the same `.class` files can be distributed and executed across different environments.

## "Write Once, Run Anywhere"
"Write Once, Run Anywhere" (WORA) means that Java code compiled on one operating system (such as Windows) can run without modification or recompilation on any other operating system (such as Linux or macOS) that has a compatible JVM installed.

Each platform provides its own native JVM implementation that translates the universal `.class` bytecode into native machine instructions at runtime, giving Java applications strong portability.

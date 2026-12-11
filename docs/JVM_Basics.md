# JVM Basics

## JDK vs JRE vs JVM
The JVM (Java Virtual Machine) is the engine that actually runs compiled Java bytecode and handles things like memory management and garbage collection on your machine. The JRE (Java Runtime Environment) includes the JVM along with the standard Java libraries needed to run a Java program.

The JDK (Java Development Kit) is what developers install to build Java applications. It contains the JRE plus development tools like the javac compiler and debugger.

## Bytecode
When you compile a .java file with javac, it does not turn directly into machine code for Windows or Linux. Instead, it compiles into an intermediate format called bytecode, which is saved inside .class files.

Because bytecode is designed for the JVM rather than a specific CPU, the same .class files can be shared and run on different machines without recompiling.

## Write Once, Run Anywhere
Write Once, Run Anywhere means you can compile your Java code on one operating system, such as Windows, and run the resulting .class files on macOS or Linux as long as a compatible JVM is installed there.

Each operating system has its own JVM implementation that reads the same bytecode and translates it into native instructions at runtime.

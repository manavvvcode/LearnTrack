JVM (Java Virtual Machine)
The JVM is the engine that actually runs Java programs.
It executes Java bytecode, manages memory, and handles things like garbage collection.

JRE (Java Runtime Environment)
The JRE provides everything needed to run a Java program:
#JVM
#Core libraries (like java.lang, java.util, etc.)
You need JRE if you only want to run Java apps, not build them.

JDK (Java Development Kit)
The JDK is used to develop Java programs.
It includes:
#JRE
#Compiler (javac)
#Debugging and development tools

Bytecode is an intermediate code generated after compiling a Java program.
It is not machine-specific, which means it cannot run directly on hardware.
The JVM converts bytecode into machine-specific instructions at runtime.

“Write once, run anywhere” means that a Java program is written and compiled once, and the resulting bytecode can run on any operating system that has a compatible JVM.
Because different systems (Windows, Linux, macOS) have their own JVM implementations, the same bytecode works everywhere without modification. This is one of Java’s biggest strengths and a major reason for its popularity in enterprise applications.
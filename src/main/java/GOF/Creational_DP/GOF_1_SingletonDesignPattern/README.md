- https://javaconceptoftheday.com/java-singleton-design-pattern-implementation-with-examples/
(Best)

- https://blog.algomaster.io/p/singleton-design-pattern

---


Constructor : private Default

Field :
1. private static ClassType : 90 % of Time 
2. private static final ClassType 
3. volatile : When Thread Saftey

Static getInstance : for Instance Retrieval

<---  Standard Approach --->
1. a) Hiding the constructors
2. b) private static variable instance of same type as of class
3. c) Providing public static method getInstance()


Types 
1. Eager
2. Eager Static 
3. Lazy
4. Lazy Thread Safe
5. Lazy Double Checking Lock
6. Bill Pugh
7. Enum Singleton

---
Types
- Eager Instantiation 
  - Eagerly Instantiated Singleton 
  - Eagerly Instantiated Static Block Singleton 
- Lazy Instantiation 
  - Lazily Instantiated Singleton
  - Lazily Instantiated Thread Safe Singleton 
  - Lazily Instantiated Double-Checked Locking Singleton 
- Bill Pugh Singleton Implementation  ?? Eager or Lazy ??
- Enum Singleton ??


----

How to safe from ?
1. Serialization
2. Reflection 



---





| Singleton Type                              | Category  | Instantiation                                                      |
| ------------------------------------------- | --------- | ------------------------------------------------------------------ |
| Eagerly Instantiated Singleton              | Eager     | At class loading                                                   |
| Eagerly Instantiated Static Block Singleton | Eager     | At class loading (static block)                                    |
| Lazily Instantiated Singleton               | Lazy      | When `getInstance()` is called                                     |
| Lazily Instantiated Thread-Safe Singleton   | Lazy      | When `getInstance()` is called (synchronized)                      |
| Double-Checked Locking Singleton            | Lazy      | When `getInstance()` is called (with synchronization + volatile)   |
| **Bill Pugh Singleton**                     | **Lazy**  | When `getInstance()` is called (static inner class initialization) |
| **Enum Singleton**                          | **Eager** | When enum class is initialized / enum constant is accessed         |

### **Classification Diagram**

```
Singleton Design Pattern
│
├── 1. Eager Instantiation
│   ├── Eagerly Instantiated Singleton
│   └── Static Block Singleton
│
├── 2. Lazy Instantiation
│   ├── Lazily Instantiated Singleton
│   ├── Thread-Safe Singleton
│   ├── Double-Checked Locking Singleton
│   └── Bill Pugh Singleton
│
└── 3. Enum Singleton
    └── Enum-based Implementation
```

### **Important Interview Points**

**1. Bill Pugh Singleton – Lazy or Eager?**

- Lazy initialization.
- Uses a static inner helper class.
- Thread-safe without explicit synchronization.
- Instance is created when the inner class is initialized.

**2. Enum Singleton – Lazy or Eager?**

- Generally classified as eager initialization.
- Instance is created when the enum class is initialized.
- Thread-safe by JVM guarantees.
- Protects against serialization and reflection-based singleton duplication.

**Remember:**

- Bill Pugh = Lazy + Thread Safe.
- Enum = Eager (class initialization) + Thread Safe.
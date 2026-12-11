## **ISP – Interface Segregation Principle**

**Definition:** A class should not be forced to implement methods it does not need.

### **1. ISP Violation**

- A large interface or abstract class contains multiple methods.
- A class is forced to implement methods that are irrelevant to it.
- It may end up with empty methods or methods throwing exceptions.

**Example:**

```
abstract class Shape {
    abstract void area();
    abstract void volume();
}
```

A `Square` doesn't have volume, but it is forced to implement `volume()`.

### **2. ISP Followed**

Split large interfaces/classes into smaller, specific ones.

```
abstract class TwoDimensionalShape {
    abstract void area();
}

abstract class ThreeDimensionalShape {
    abstract void area();
    abstract void volume();
}
```

- `Square` extends `TwoDimensionalShape`.
- `Cube` extends `ThreeDimensionalShape`.

Now each class implements only what it needs.

### **3. Real-world banking example**

- `SavingsAccount`: deposit + withdraw.
- `FixedDepositAccount`: deposit only.

Don't force `FixedDepositAccount` to implement `withdraw()` if it doesn't support withdrawals.

### **4. Key takeaway**

**ISP = Keep interfaces small and specific.**

Remember the difference:

- **ISP:** Does the class have to implement unnecessary methods?
- **LSP:** Can a child class replace its parent without breaking expected behavior?
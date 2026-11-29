### **Open/Closed Principle (OCP)**

**Definition:** A class should be **open for extension but closed for modification**.

**Explanation:**

- We should be able to add new functionality without modifying existing, tested code.
- Instead of changing existing code whenever a new feature is added, we should extend its behaviour using inheritance, interfaces or abstraction.
- This reduces the chances of breaking existing functionality.

**Example: Payment System**

Suppose we have different payment methods:

- `CreditCardPayment`
- `UPIPayment`
- `CashPayment`

Instead of modifying the existing payment-processing class whenever a new payment method is introduced, we can create new classes that implement a common `Payment` interface.

**Benefits:**

1. Reduces changes to existing code.
2. Makes adding new features easier.
3. Reduces the chances of introducing bugs.
4. Improves code maintainability.

**Remember:**

- Open for Extension → We can add new functionality.
- Closed for Modification → We don't need to change existing code.
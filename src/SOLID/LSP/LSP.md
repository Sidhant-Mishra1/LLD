### **Liskov Substitution Principle (LSP)**

**Definition:** Objects of a parent class should be replaceable with objects of its child classes without affecting the correctness of the program.

**Explanation:**

- A child class should properly follow the behaviour expected from its parent class.
- Child classes should not break the functionality of the parent class.
- Wherever a parent class object is used, its child class object should also work correctly.
- A child class should not remove or weaken the expected behaviour of the parent class.

**Example:**

Suppose we have a `Bird` parent class with a `fly()` method.

- `Sparrow` can fly, so it can inherit the `fly()` behaviour.
- `Penguin` cannot fly, so making it inherit a `fly()` method would violate LSP.

**Benefits:**

1. Makes inheritance more reliable.
2. Prevents unexpected behaviour.
3. Improves code reusability and maintainability.

**Remember:** Child classes should be usable wherever their parent classes are expected, without breaking the program.
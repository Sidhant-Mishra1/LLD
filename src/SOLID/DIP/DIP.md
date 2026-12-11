## **DIP – Dependency Inversion Principle**

**Definition:** High-level modules should not depend on low-level modules. Both should depend on abstractions.

### **1. DIP Violation**

A high-level class directly depends on concrete implementations.

**Example:**

```
class DatabaseUpdater {

    SqlDatabase db = new SqlDatabase();

    void update() {
        db.save();
    }
}
```

**Problem:**

- `DatabaseUpdater` is tightly coupled to `SqlDatabase`.
- Switching to MongoDB requires modifying `DatabaseUpdater`.

### **2. DIP Followed**

Introduce an abstraction (interface or abstract class).

```
abstract class Database {
    abstract void save();
}

class SqlDatabase extends Database {
    void save() {
        System.out.println("Saving to SQL");
    }
}

class MongoDatabase extends Database {
    void save() {
        System.out.println("Saving to MongoDB");
    }
}

class DatabaseUpdater {

    Database db;

    DatabaseUpdater(Database db) {
        this.db = db;
    }

    void update() {
        db.save();
    }
}
```

Now `DatabaseUpdater` depends on the `Database` abstraction rather than a specific database.

### **3. Benefits of DIP**

- Reduces tight coupling.
- Makes code easier to maintain.
- Makes implementations easier to replace.
- Improves testability.
- Makes adding new implementations easier.

### **4. DIP vs DI**

| DIP                             | DI                                |
| ------------------------------- | --------------------------------- |
| Design principle                | Design technique                  |
| Depend on abstractions          | Inject dependencies from outside  |
| Focuses on dependency structure | Focuses on providing dependencies |

### **5. Important points**

- Abstraction can be an interface or abstract class.
- High-level modules should not directly depend on low-level implementations.
- Constructor Injection is a common way to achieve DI.
- DI can help implement DIP.

### **Key takeaway**

**DIP = Depend on abstractions, not concrete implementations.**

Remember with your database example:

`DatabaseUpdater` should depend on `Database`, not directly on `SqlDatabase` or `MongoDatabase`.
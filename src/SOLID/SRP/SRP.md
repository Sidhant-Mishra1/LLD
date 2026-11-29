### **Single Responsibility Principle (SRP)**

**Definition:** A class should have only one responsibility, meaning it should have only one reason to change.

**Explanation:**

- A class should focus on doing only one specific task.
- Different responsibilities should be handled by different classes.
- If multiple responsibilities are combined in one class, changes in one functionality might affect the others.
- Separating responsibilities makes code easier to maintain, modify, test and debug.

**Example: Employee Management**

Instead of having one `Employee` class that calculates salary and generates reports, create separate classes:

- `Salary` → Responsible for calculating salary.
- `Report` → Responsible for generating employee reports.
- `Employee` → Responsible for storing employee details.

**Benefits:**

1. Less dependency between functionalities.
2. Easier debugging and maintenance.
3. Changes in one class don't unnecessarily affect other classes.

**Remember:** One class should have one clear responsibility and one reason to change.
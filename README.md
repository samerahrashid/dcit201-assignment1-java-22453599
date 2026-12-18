# DCIT 201: Programming I — Assignment 1
**Object-Oriented Programming Principles in Java**

- **Name:** Samerah Rashid
- **Student ID:** 22453599
- **Repository Link:** https://github.com/samerahrashid/dcit201-assignment1-java-22453599

---

## How to Run Each Question

Each question is in its own folder and compiles and runs independently:

### Question 1: Encapsulation
```bash
cd q1-encapsulation
javac *.java
java WalletTest
```

### Question 2: Inheritance
```bash
cd q2-inheritance
javac *.java
java VehicleTest
```

### Question 3: Polymorphism
```bash
cd q3-polymorphism
javac *.java
java PayrollTest
```

### Question 4: Abstraction
```bash
cd q4-abstraction
javac *.java
java NotificationTest
```

---

## Program Outputs

### Question 1 Output
```text
--- Deposits ---
Valid deposit (2000): true
Invalid deposit (-50): false

--- Withdrawals ---
Wrong PIN withdrawal: false
Successful withdrawal (500): true
Withdrawal larger than balance (5000): false

--- Transfer ---
Transfer 300 from Ama to Kwame: true

--- Daily Limit Test ---
Withdrawal breaking daily limit (4500): false

--- PIN Change ---
Change PIN (1234 -> 5678): true
Withdraw with new PIN (5678): true

--- Invalid Phone Number ---
Caught error: Phone number must be 10 digits starting with 0.

--- Final Wallets ---
Ama Mensah (024****567): GHS 7100.00 | Transactions: 5
Kwame Boateng (055****543): GHS 300.00 | Transactions: 1
```

### Question 2 Output
```text
Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Circle
Fare for 20 km: GHS 21.00

Reg: GW-5678-23 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 48.00

Reg: AS-9012-22 | Capacity: 45 | Company: STC
Fare for 20 km: GHS 55.00

Reg: GE-3456-24 | Capacity: 35 | Company: VIP Jeoun | Wi-Fi: Yes
Fare for 20 km: GHS 90.00
```

### Question 3 Output
```text
--- Staff List ---
ST001 - Kofi Owusu (Salaried): GHS 4500.00
ST002 - Abena Darko (Hourly): GHS 4375.00
ST003 - Yaw Boateng (Commission): GHS 3500.00
ST004 - Efua Mensah (Intern): GHS 1200.00

Total Payroll: GHS 13575.00

--- Bonus for Kofi Owusu ---
Default bonus (10%): GHS 450.00
Custom bonus (15%): GHS 675.00

--- Staff Descriptions ---
Kofi Owusu is on a fixed amount.
Abena Darko worked 170 hours.
Yaw Boateng sold GHS 15000.00 worth of goods.
Efua Mensah is on a fixed amount.
```

### Question 4 Output
```text
--- Sending All Notifications ---
[SMS] To: 0241234567 | "Reminder: Your DCIT 201 Progra..." | Cost: GHS 0.10
[Email] To: student@ug.edu.gh | "Welcome to DCIT 201! Classes s..." | Cost: GHS 0.00
[Push] To: tok_abc123456789 | "New grade posted for Quiz 1." | Cost: GHS 0.00
FAILED [SMS] Invalid recipient: 12345
Total Cost: GHS 0.10

--- Scheduling Valid Notifications ---
Scheduled SMS to 0241234567 at 2026-09-15 09:00
Scheduled Email to student@ug.edu.gh at 2026-09-15 09:00
```

---

## "In Your README" Answers

### Question 1: Encapsulation
- **Why there is no `setBalance()` and no `getPin()`:**
  `setBalance()` would allow outside code to set the balance to any arbitrary number (even negative values) without going through `deposit()` or `withdraw()`, bypassing validation, transaction counting, and daily limit checks. `getPin()` would expose the user's secret PIN to any external code, breaking security.
- **What could go wrong if `balance` were `public`:**
  Any external code could directly change `wallet.balance = -5000` or `wallet.balance = 1000000` without a valid PIN, without respecting the daily limit, and without incrementing `transactionCount`.

### Question 2: Inheritance
- **Class Hierarchy:**
```text
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus
```
- **Overriding `getRegistrationNumber()` in `Taxi`:**
  Compiler error:
  ```text
  error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    overridden method is final
  ```
  **Explanation:** In `Vehicle`, `getRegistrationNumber()` is marked `final`, which means subclasses are not allowed to override it. This guarantees that the registration number getter behaves consistently for all vehicles.

### Question 3: Polymorphism
- **Compile-time polymorphism:**
  Method overloading in `Payroll`: `calculateBonus(Employee e)` and `calculateBonus(Employee e, double percent)`. The compiler decides which method to call based on the number and types of arguments.
- **Run-time polymorphism:**
  Method overriding in `Employee` subclasses (`calculatePay()` and `getRole()`), and calling them on `Employee[]` elements in `PayrollTest` and `Payroll.totalPayroll()`.
- **Why each employee prints the correct role even though the array type is `Employee[]`:**
  In Java, method calls on objects are resolved at run-time based on the actual object type in memory (dynamic dispatch), not the reference type (`Employee`). Because `toString()` calls `getRole()` and `calculatePay()`, Java invokes the overridden version belonging to each actual subclass (`HourlyEmployee`, `CommissionEmployee`, `Intern`, or `Employee`).

### Question 4: Abstraction
- **Trying `new Notification(...)` in `main`:**
  Compiler error:
  ```text
  error: Notification is abstract; cannot be instantiated
  ```
  **Explanation:** `Notification` is an `abstract` class, meaning it is an incomplete blueprint with abstract methods (`getChannel()`, `isValidRecipient()`, `getCost()`) that have no implementation. You can only instantiate concrete subclasses like `SmsNotification`, `EmailNotification`, or `PushNotification`.
- **Why `Notification` is an abstract class while `Schedulable` is an interface:**
  `Notification` represents a shared "is-a" base type with common state (`recipient`, `message`) and shared concrete behavior (`send()`). `Schedulable` represents an optional capability ("can-do") that only some notifications (`SmsNotification` and `EmailNotification`, but not `PushNotification`) support.

---

## AI Tool Statement
I used an AI coding assistant to help structure the classes, check edge cases, and review my Java syntax. I read through, tested, and verified all the code myself.

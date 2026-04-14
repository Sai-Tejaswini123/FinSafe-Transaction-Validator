# FinSafe Transaction Validator

## 📌 Overview

This is a simple Java console-based application that simulates a digital wallet system. The project focuses on validating transactions and preventing users from spending more than their available balance.

---

## 💼 Problem Statement

In many digital wallet systems, users may face overdraft issues due to delayed transaction processing. This project ensures that every transaction is validated before processing to avoid such errors.

---

## ✅ Features

* Deposit money into account
* Withdraw money with proper validation
* Prevent overdraft using custom exception
* Handle invalid inputs (negative values)
* Store last 5 transactions
* Display mini statement
* Check current balance

---

## 🛠️ Concepts Used

* Classes and Objects
* Encapsulation
* Exception Handling
* ArrayList
* User Input (Scanner)

---

## ▶️ How to Run

1. Open command prompt in project folder
2. Compile the code:

```
javac Main.java
```

3. Run the program:

```
java Main
```

---

## 🧪 Sample Output

```
Enter Account Holder Name: Sai
Enter Initial Balance: 1000

1. Deposit
2. Withdraw
3. View Transactions
4. Check Balance
5. Exit

Enter choice: 1
Enter amount: 500
Amount deposited successfully!

Enter choice: 4
Current Balance: 1500.0

Enter choice: 2
Enter amount: 300
Transaction successful!

Enter choice: 4
Current Balance: 1200.0

Enter choice: 2
Enter amount: 2000
Insufficient balance

Enter choice: 2
Enter amount: -100
Invalid amount

Enter choice: 3
Last Transactions:
500.0
-300.0

Enter choice: 5
Exiting...
```

## 🧪 Sample Flow

* Enter account holder name and initial balance
* Choose options from menu
* Perform deposit or withdrawal
* View transaction history
* Check balance

---

## 📁 Project Structure

```
FinSafe/
│── Main.java
│── README.md
```

---

## 👩‍💻 Author

Sai Tejaswini Puppala

---

## ⭐ Conclusion

This project helped me understand how Java can be used to implement real-world logic like transaction validation, exception handling, and maintaining transaction history. It is a simple but practical application of core Java concepts.

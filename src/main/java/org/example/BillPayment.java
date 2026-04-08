package org.example;

public class BillPayment {

    public double payBill(double amount, double balance) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Invalid amount");
        }

        if (balance < amount) {
            throw new IllegalArgumentException("Insufficient balance");
        }

        return balance - amount;
    }
}
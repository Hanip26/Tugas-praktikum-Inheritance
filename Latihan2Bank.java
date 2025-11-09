/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pertemuan7;

/**
 *
 * @author msi
 */
// Latihan2Bank.java
class Account {
    String accNo;
    double balance;

    Account(String accNo, double balance) {
        this.accNo = accNo;
        this.balance = balance;
    }

    void display() {
        System.out.println("Account No: " + accNo + ", Balance: Rp," + balance);
    }
}

class SavingsAccount extends Account {
    double interestRate;

    SavingsAccount(String accNo, double balance, double interestRate) {
        super(accNo, balance);
        this.interestRate = interestRate;
    }

    void addInterest() {
        balance += balance * interestRate;
    }
}

class CheckingAccount extends Account {
    double overdraftLimit;

    CheckingAccount(String accNo, double balance, double overdraftLimit) {
        super(accNo, balance);
        this.overdraftLimit = overdraftLimit;
    }
}

public class Latihan2Bank {
    public static void main(String[] args) {
        Account[] accounts = {
            new SavingsAccount("A001", 1000000, 0.05),
            new CheckingAccount("A002", 2000000, 500),
            new SavingsAccount("A003", 1500000, 0.04)
        };

        System.out.println("--- Saldo Awal ---");
        for (Account acc : accounts) {
            System.out.println("Account No: " + acc.accNo + ", Balance: Rp," + acc.balance);
        }

        System.out.println("\n--- Saldo Setelah Dihitung Bunga ---");
        for (Account acc : accounts) {
            if (acc instanceof SavingsAccount) {
                ((SavingsAccount) acc).addInterest();
            }
            System.out.println("Account No: " + acc.accNo + ", Balance: Rp," + acc.balance);
        }
    }
}

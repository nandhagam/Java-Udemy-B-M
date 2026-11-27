package org.LearnInheritance;

public class AccountCustomer {

    double balance;
    String accountNumber;
    String customerName;
    String accountType;
    String phoneNumber;
    String dob;
    String email;

    void setBalance(double balance) {
        this.balance = balance;
    }

    double getBalance() {
        return balance;
    }

    void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    String getAccountNumber() {
        return accountNumber;
    }

    void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    String getCustomerName() {
        return customerName;
    }

    void setAccountType(String accountType) {
        this.accountType = accountType;
    }

    String getAccountType() {
        return accountType;
    }

    void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    String getPhoneNumber() {
        return phoneNumber;
    }

    void setDob(String dob) {
        this.dob = dob;
    }

    String getDob() {
        return dob;
    }

    void setEmail(String email) {
        this.email = email;
    }

    String getEmail() {
        return email;
    }

    AccountCustomer(double balance, String accountNumber, String customerName, String accountType, String phoneNumber,
            String dob, String email) {
        this.balance = balance;
        this.accountNumber = accountNumber;
        this.customerName = customerName;
        this.accountType = accountType;
        this.phoneNumber = phoneNumber;
        this.dob = dob;
        this.email = email;
    }

    AccountCustomer(double balance, String accountNumber, String customerName, String accountType) {
        this.balance = balance;
        this.accountNumber = accountNumber;
        this.customerName = customerName;
        this.accountType = accountType;
    }

    void closeAccount() {
        System.out.println("Account closed for customer: " + customerName);
    }
}

class SavingsAccount extends AccountCustomer {
    double interestRate;

    SavingsAccount(double balance, String accountNumber, String customerName, String accountType, double interestRate) {
        super(balance, accountNumber, customerName, accountType);
        this.interestRate = interestRate;
    }

    void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited: " + amount + ". New balance: " + balance);
    }

    void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Withdrew: " + amount + ". New balance: " + balance);
        } else {
            System.out.println("Insufficient funds for withdrawal.");
        }
    }

    void fixedDeposit(double amount, int months) {
        double interest = (amount * interestRate * months) / 100;
        balance += amount + interest;
        System.out.println("Fixed deposit of " + amount + " for " + months + " months. Interest earned: " + interest
                + ". New balance: " + balance);
    }

    void liquidateFixedDeposit(double amount, int months) {
        double interest = (amount * interestRate * months) / 100;
        balance += amount + interest;
        System.out.println("Liquidated fixed deposit of " + amount + " for " + months + " months. Interest earned: "
                + interest + ". New balance: " + balance);
    }
}

class LoanAccount extends AccountCustomer {
    double loanAmount;
    double interestRate;

    LoanAccount(double balance, String accountNumber, String customerName, String accountType, double loanAmount,
            double interestRate) {
        super(balance, accountNumber, customerName, accountType);
        this.loanAmount = loanAmount;
        this.interestRate = interestRate;
    }

    void payEMI(double amount) {
        if (amount <= loanAmount) {
            loanAmount -= amount;
            System.out.println("Paid EMI: " + amount + ". Remaining loan amount: " + loanAmount);
        } else {
            System.out.println("EMI payment exceeds the outstanding loan.");
        }
    }

    void repayLoan(double amount) {
        if (amount <= loanAmount) {
            loanAmount -= amount;
            System.out.println("Repaid: " + amount + ". Remaining loan amount: " + loanAmount);
        } else {
            System.out.println("Repayment amount exceeds the outstanding loan.");
        }
    }

    void topupLoan(double amount) {
        loanAmount += amount;
        System.out.println("Topped up loan by: " + amount + ". New loan amount: " + loanAmount);
    }

}

class BankAccount {

    public static void main(String[] args) {
        SavingsAccount savingsAccount = new SavingsAccount(1000.0, "SA123", "John Doe", "Savings", 5.0);
        savingsAccount.deposit(500.0);
        savingsAccount.withdraw(200.0);
        savingsAccount.fixedDeposit(1000.0, 12);
        savingsAccount.liquidateFixedDeposit(1000.0, 12);

        LoanAccount loanAccount = new LoanAccount(0.0, "LA456", "Jane Smith", "Loan", 5000.0, 10.0);
        loanAccount.payEMI(1000.0);
        loanAccount.repayLoan(2000.0);
        loanAccount.topupLoan(1500.0);
    }
}
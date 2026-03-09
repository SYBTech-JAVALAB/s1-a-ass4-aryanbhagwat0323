import java.util.Scanner;

abstract class BankAccount {
    double balance;

   
    BankAccount(double balance) {
        this.balance = balance;
    }

    abstract void withdraw(double amount);
    abstract void deposit(double amount);

    void displayBalance() {
        System.out.println("Current Balance: " + balance);
    }
}

class SavingsAcc extends BankAccount {

    SavingsAcc(double balance) {
        super(balance);
    }

    void withdraw(double amount) {
        if (balance - amount >= 1000) {
            balance -= amount;
            System.out.println("Withdrawal successful.");
        } else {
            System.out.println("Minimum balance of 1000 must be maintained!");
        }
    }

    void deposit(double amount) {
        balance += amount;
        System.out.println("Deposit successful.");
    }
}

class CurrentAcc extends BankAccount {

    CurrentAcc(double balance) {
        super(balance);
    }

    void withdraw(double amount) {
        if (balance - amount >= -5000) {
            balance -= amount;
            System.out.println("Withdrawal successful.");
        } else {
            System.out.println("Overdraft limit of 5000 exceeded!");
        }
    }

    void deposit(double amount) {
        balance += amount;
        System.out.println("Deposit successful.");
    }
}

public class assign4 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        
        System.out.print("Enter initial balance for Savings Account (greater than 1000): ");
        double sBal = sc.nextDouble();

        if (sBal >1000){
        SavingsAcc sa = new SavingsAcc(sBal);


        System.out.print("Enter amount to withdraw from Savings: ");
        sa.withdraw(sc.nextDouble());

        System.out.print("Enter amount to deposit in Savings: ");
        sa.deposit(sc.nextDouble());

        sa.displayBalance();
        }
        else{
            System.out.println("Balance should be greater than 1000!");
            System.exit(0);
        }

        System.out.println("");

        System.out.print("Enter initial balance for Current Account: ");
        double cBal = sc.nextDouble();

        CurrentAcc ca = new CurrentAcc(cBal);

        System.out.print("Enter amount to withdraw from Current: ");
        ca.withdraw(sc.nextDouble());

        System.out.print("Enter amount to deposit in Current: ");
        ca.deposit(sc.nextDouble());

        ca.displayBalance();

        sc.close();
    }
}


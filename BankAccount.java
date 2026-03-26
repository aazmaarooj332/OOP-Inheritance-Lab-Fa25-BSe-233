public class BankAccount {
    private String accountNo;
    private String holderName;
    private double balance;
    BankAccount(String accountNo,String holderName,double balance){
        this.accountNo = accountNo;
        this.holderName = holderName;
        this.balance = balance;
    }
     public double getBalance() {
        return balance;
    }
     public void withDraw(double amount) {
        if (amount <= balance) {
            this.balance -= amount;
            System.out.println("Withdrawn: " + amount);
        } else {
            System.out.println("wrong balance");
        }
    }
     public void deposit(double amount) {
        this.balance += amount;
        System.out.println("Deposited: " + amount);
    }
     public void displayInfo() {
        System.out.println("Account No: " + accountNo);
        System.out.println("Holder Name: " + holderName);
        System.out.println("Balance: " + balance);
    }
     public String toString() {
        return accountNo + " - " + holderName + " - " + balance;
     }
     public double calculateInterest() {
        return 0;
    }
    }



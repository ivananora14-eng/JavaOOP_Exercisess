class BankAccount {
    String accountNumber;
    String holderName;
    double balance;

    BankAccount(String accountNumber, String holderName, double balance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;
    }
    public void deposit(double amount) {
        balance += amount;
        System.out.println(holderName + "deposited " + amount);
    }
    public void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println(holderName + "withdrAw " + amount);
        } else {
            System.out.println("not enough balance to withdraw " + amount);
        }
    }
    public void checkBalance() {
        System.out.println("Current balance: " + balance);
    }
}
class SavingsAccount extends BankAccount {
    double interestRate;
    SavingsAccount(String accountNumber, String holderName, double balance, double interestRate) {
        super(accountNumber, holderName, balance);
        this.interestRate = interestRate;
    }
    public void applyInterest() {
        double interest = balance * (interestRate / 20);
        balance += interest;
        System.out.println("Interest of " + interest + " added. New balance: " + balance);
    }
}
public class BankAccount1 {
    public static void main(String[] args) {
        SavingsAccount account = new SavingsAccount("004321", "Selrahc", 5000, 3.5);

        account.checkBalance();
        account.deposit(1500);
        account.withdraw(2000);
        account.applyInterest();
        account.checkBalance();
    }
}

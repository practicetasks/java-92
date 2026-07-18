package t6_classes_objects.example_2;

public class BankAccount {
    double balance;
    String owner;

    void deposit(int amount) {
        balance += amount;
    }

    void transfer(BankAccount otherAccount, int amount) {
        balance -= amount;
        otherAccount.balance += amount;
    }
}

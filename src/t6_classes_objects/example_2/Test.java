package t6_classes_objects.example_2;

import t6_classes_objects.task_1.Product;

public class Test {
    public static void main(String[] args) {
        BankAccount firstAccount = new BankAccount();
        firstAccount.owner = "bob";
        firstAccount.deposit(240);
        firstAccount.deposit(100);

        BankAccount secondAccount = new BankAccount();
        secondAccount.owner = "jack";

        firstAccount.transfer(secondAccount, 120);

        System.out.println(firstAccount.balance);
        System.out.println(secondAccount.balance);

        BankAccount account = new BankAccount();
        account.owner = "Dan";
        account.deposit(250);
        account.deposit(120);

        Product product = new Product();
        product.name = "AirPods 3";
        product.price = 172;

//        account.buy(product); // Товар 'AirPods 3' куплен


    }
}

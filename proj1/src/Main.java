public class Main {
    public static void main(String[] args){
        BankAccount account1 = new BankAccount("Роман");
        BankAccount account2 = new BankAccount("Андрей");
        System.out.println("счет 1: " + account1);
        System.out.println("счет 2: " + account2);

        account1.deposit(1000);
        System.out.println(account1.name + ' ' + account1.balance);

        account2.deposit(500);
        System.out.println(account2.name + ' ' + account2.balance);

        account1.withdraw(300);
        System.out.println(account1.name + ' ' + account1.balance);

        account2.withdraw(200);
        System.out.println(account2.name + ' ' + account2.balance);

        account1.withdraw(1000);
        System.out.println(account1.name + ' ' + account1.balance);

        account1.transfer(account2, 200);
        System.out.println(account1.name + ' ' + account1.balance);
        System.out.println(account2.name + ' ' + account2.balance);

        account1.transfer(account2, 1000);
        System.out.println(account1.name + ' ' + account1.balance);
        System.out.println(account2.name + ' ' + account2.balance);

        System.out.println("итог:");
        System.out.println("счет 1: " + account1);
        System.out.println("счет 2: " + account2);
    }
}

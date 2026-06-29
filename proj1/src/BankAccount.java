import java.time.LocalDateTime;

public  class BankAccount {
    public BankAccount(String name) {
        this.name = name;
        balance = 0 ;
        date = LocalDateTime.now() ;
        block = false;
    }
    String name;
    int balance;
    LocalDateTime date;
    boolean block;
    public boolean deposit(int amount) {
        if ((amount <= 0) || (block)) {
            System.out.println("ошибка");
            return false;
        }
        balance += amount;
        System.out.println("успешно");
        return true;

    }
    public boolean withdraw(int amount) {
        if ((amount <= 0) || (amount > balance) || (block)){
            System.out.println("ошибка");
            return false;
        }
        balance -= amount;
        System.out.println("успешно");
        return true;

    }
    public boolean transfer(BankAccount otherAccount, int amount) {
        if ((otherAccount == null) || (amount <= 0) || (block) || (otherAccount.block) || (amount>balance)){
            System.out.println("ошибка");
            return false;
        }
        this.balance -= amount;
        otherAccount.balance += amount;
        System.out.println("успешно");
        return true;
    }
    public String toString() {
        return "BankAccount{" +
                "владелец='" + name + '\'' +
                ", баланс=" + balance +
                ", дата открытия=" + date +
                ", заблокирован=" + (block ? "да" : "нет") +
                '}';
    }

}
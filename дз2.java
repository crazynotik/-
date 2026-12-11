public class Main {

    public static void main(String[] args) {
        BankAccount account = new BankAccount("RU123456789");
        System.out.println("Номер счета: " + account.getAccountNumber());

        Parent parent = new Parent();
        parent.displayMessage();
        Child child = new Child();
        child.displayMessage();

        int sum = MathUtils.add(15, 25);
        System.out.println("Сумма (MathUtils): " + sum);

        new Counter();
        new Counter();
        new Counter();
        System.out.println("Создано объектов Counter: " + Counter.count);

        double radius = 5.0;
        double area = Constants.PI * radius * radius;
        System.out.println("Площадь круга: " + area);
    }
}

class BankAccount {
    private final String accountNumber;

    public BankAccount(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getAccountNumber() {
        return accountNumber;
    }
}

class Parent {
    public final void displayMessage() {
        System.out.println("This is a final method");
    }
}

class Child extends Parent {
}

class MathUtils {
    public static int add(int a, int b) {
        return a + b;
    }
}

class Counter {
    public static int count = 0;

    public Counter() {
        count++;
    }
}

class Constants {
    public static final double PI = 3.14159;
}

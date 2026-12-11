public class Main {

    public static void main(String[] args) {
        sayHello();

        solveSquareEquation(1, -5, 6);

        int result = sum(10, 25);
        System.out.println("Сумма: " + result);

        System.out.println("Палиндромы (сумма цифр > 10):");
        for (int i = 1; i <= 500; i++) {
            if (isSpecialPalindrome(i)) {
                System.out.print(i + " ");
            }
        }
    }

    public static void sayHello() {
        System.out.println("Привет, мир!");
    }

    public static void solveSquareEquation(double a, double b, double c) {
        double d = b * b - 4 * a * c;

        if (d > 0) {
            double x1 = (-b + Math.sqrt(d)) / (2 * a);
            double x2 = (-b - Math.sqrt(d)) / (2 * a);
            System.out.println("Корни: " + x1 + " и " + x2);
        } else if (d == 0) {
            double x = -b / (2 * a);
            System.out.println("Один корень: " + x);
        } else {
            System.out.println("Корней нет");
        }
    }

    public static int sum(int a, int b) {
        return a + b;
    }

    public static boolean isSpecialPalindrome(int num) {
        int original = num;
        int reversed = 0;
        int digitSum = 0;

        while (num > 0) {
            int lastDigit = num % 10;
            reversed = reversed * 10 + lastDigit;
            digitSum += lastDigit;
            num /= 10;
        }

        return (original == reversed) && (digitSum > 10);
    }
}

import java.util.Scanner;

public class Fraction {
    // Поля класса
    private int numerator;
    private int denominator;
    private static final Scanner scanner = new Scanner(System.in);

    // Методы доступа (геттеры и сеттеры) к полям
    public int getNumerator() {
        return numerator;
    }
    public void setNumerator(int numerator) {
        this.numerator = numerator;
    }
    public int getDenominator() {
        return denominator;
    }
    public void setDenominator(int denominator) {
        this.denominator = denominator;
    }

    // Метод для ввода данных с клавиатуры
    public void inputData() {
        System.out.print("Введите числитель:>");
        numerator = Integer.parseInt(scanner.nextLine());
        System.out.print("Введите знаменатель:>");
        denominator = Integer.parseInt(scanner.nextLine());
    }

    // Метод для вывода данных на экран
    public void outputData() {
        System.out.println("Числитель: " + numerator);
        System.out.println("Знаменатель: " + denominator);
    }

    // Нахождение НОД
    private static int gcd(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }


}

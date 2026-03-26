import java.util.Scanner;

public class Fraction {
    // Поля класса
    private int numerator;
    private int denominator;
    private static final Scanner scanner = new Scanner(System.in);

    // Конструктор по умолчанию
    public Fraction() {
        this(0, 1);
    }

    // Конструктор с параметрами
    public Fraction(int numerator, int denominator) {
        if (denominator == 0) {
            throw new IllegalArgumentException("Знаменатель не может быть равен нулю.");
        }
        this.numerator = numerator;
        this.denominator = denominator;
        reduce(); // Сокращаем дробь при создании
    }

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
        System.out.println(numerator + "/" + denominator);
    }

    // Сокращение дроби
    private void reduce() {
        int gcdValue = gcd(numerator, denominator);
        numerator /= gcdValue;
        denominator /= gcdValue;
        // Приводим к стандартному виду: если знаменатель отрицательный, переносим минус в числитель
        if (denominator < 0) {
            numerator = -numerator;
            denominator = -denominator;
        }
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
    // Сложение дробей
    public Fraction add(Fraction other) {
        int newNumerator = this.numerator * other.denominator + other.numerator * this.denominator;
        int newDenominator = this.denominator * other.denominator;
        return new Fraction(newNumerator, newDenominator);
    }
    // Вычитание дробей
    public Fraction subtract(Fraction other) {
        int newNumerator = this.numerator * other.denominator - other.numerator * this.denominator;
        int newDenominator = this.denominator * other.denominator;
        return new Fraction(newNumerator, newDenominator);
    }

    // Умножение дробей
    public Fraction multiply(Fraction other) {
        int newNumerator = this.numerator * other.numerator;
        int newDenominator = this.denominator * other.denominator;
        return new Fraction(newNumerator, newDenominator);
    }

    // Деление дробей
    public Fraction divide(Fraction other) {
        if (other.numerator == 0) {
            throw new ArithmeticException("Деление на ноль невозможно.");
        }
        int newNumerator = this.numerator * other.denominator;
        int newDenominator = this.denominator * other.numerator;
        return new Fraction(newNumerator, newDenominator);
    }


}

/*
Задание 1
Реализуйте класс «Человек». Необходимо хранить в полях класса:
ФИО, дату рождения, контактный телефон, город, страну, домашний адрес.
Реализуйте методы класса для ввода данных, вывода данных, реализуйте
доступ к отдельным полям через методы класса.

Задание 2
Создайте класс «Город». Необходимо хранить в полях класса: название
города, название региона, название страны, количество жителей в городе,
почтовый индекс города, телефонный код города. Реализуйте методы
класса для ввода данных, вывода данных, реализуйте доступ к отдельным
полям через методы класса.

Задание 3
Создайте класс «Страна». Необходимо хранить в полях класса:
название страны, название континента, количество жителей в стране,
телефонный код страны, название столицы, название городов страны.
Реализуйте методы класса для ввода данных, вывода данных, реализуйте
доступ к отдельным полям через методы класса.

Задание 4
Создайте класс «Дробь». Необходимо хранить в полях класса:
числитель и знаменатель. Реализуйте методы класса для ввода данных,
вывода данных, реализуйте доступ к отдельным полям через методы класса.
Также создайте методы класса для выполнения арифметических операций
(сложение, вычитание, умножение, деление, и т.д.).

Задание 5
К уже реализованному классу «Человек» добавьте статический метод, который
при вызове возвращает количество созданных объектов класса «Человек».

Задание 6
Создайте класс для подсчета площади геометрических фигур. Класс
должен предоставлять функциональность для подсчета площади треугольника
по разным формулам, площади прямоугольника, площади квадрата, площади
ромба. Методы класса для подсчета площади должны быть реализованы с
помощью статических методов. Также класс должен считать количество
подсчетов площади и возвращать это значение с помощью статического метода.

Задание 7
Создайте класс для подсчета максимума из четырех аргументов, минимума из
четырех аргументов, среднеарифметического из четырех аргументов, факториала
аргумента. Функциональность надо реализовать в виде статических методов.

Задание 8
Создайте класс Human, который будет содержать информацию о человеке.
С помощью механизма наследования, реализуйте класс Builder (содержит
информацию о строителе), класс Sailor (содержит информацию о моряке),
класс Pilot (содержит информацию о летчике).
Каждый из классов должен содержать необходимые для работы методы.

Задание 9
Создайте класс Passport (паспорт), который будет содержать паспортную
информацию о гражданине заданной страны. С помощью механизма наследования,
реализуйте класс ForeignPassport (загранпаспорт) производный от Passport.
Напомним, что заграничный паспорт содержит помимо паспортных данных,
также данные о визах, номер заграничного паспорта.
Каждый из классов должен содержать необходимые методы.

Задание 10
Создать абстрактный базовый класс Worker (работника) с методом Print().
Создайте четыре производных класса: President, Security, Manager, Engineer.
Переопределите метод.
Print() для вывода информации, соответствующей каждому типу работника.

Задание 11
Создайте абстрактный базовый класс «Фигура» с абстрактным методом для
подсчета площади. Создайте производные классы: прямоугольник, круг,
прямоугольный треугольник, трапеция со своими реализациями метода для
подсчета площади. Для проверки определите массив ссылок на абстрактный
класс, которым присваиваются адреса различных объектов классов-потомков.

Задание 12
Создайте интерфейс IShow. В нём должно быть два метода void Print() и
void Print(String info). Метод Print() отображает информацию, метод
Print(String info) отображает информацию и то информационное сообщение,
которое было указано в параметре info.
Создайте класс Array (массив целого типа) с необходимыми методами.
Этот класс должен имплементировать интерфейс IShow.
Метод Print() — отображает на экран элементы массива.
Метод  Print(String info) — отображает на экран элементы массива и
информационное сообщение, указанное в параметре info.
Напишите код для тестирования полученной функциональности.
 */

import java.util.Scanner;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        IO.println(String.format("ДОМАШНЕЕ ЗАДАНИЕ 3"));
        //createHuman();
        //createCity();
        //createCountry();
        //createFraction();
        //countCreates();
        //areaCalc();
        mathFunc();
    }

    private static void createHuman(){
        Human human = new Human();
        human.inputData();
        System.out.println("Вы ввели:");
        human.outputData();
        System.out.println("Номер телефона указан неверно: " + human.getPhone());
        System.out.print("Введите новый номер телефона:>");
        human.setPhone(scanner.nextLine());
        System.out.println("Данные обновлены:");
        human.outputData();
    }
    private static void createCity(){
        City city = new City();
        city.inputData();
        System.out.println("Вы ввели:");
        city.outputData();
        System.out.println("Количество жителей указано неверно: " + city.getPopulation());
        System.out.print("Уточните число жителей:>");
        city.setPopulation(scanner.nextLine());
        System.out.println("Данные обновлены:");
        city.outputData();
    }
    private static void createCountry(){
        Country country = new Country();
        country.inputData();
        System.out.println("Вы ввели:");
        country.outputData();
        System.out.println("Название столицы указано неверно: " + country.getCapital());
        System.out.print("Уточните название столицы:>");
        country.setCapital(scanner.nextLine());
        System.out.println("Данные обновлены:");
        country.outputData();
    }
    private static void createFraction(){
        System.out.println("Введите первую дробь:");
        Fraction fraction1 = new Fraction();
        fraction1.inputData();
        System.out.println("Вы ввели:");
        fraction1.outputData();
        System.out.println("Введите вторую дробь:");
        Fraction fraction2 = new Fraction();
        fraction2.inputData();
        System.out.println("Вы ввели:");
        fraction2.outputData();

        Fraction sum = fraction1.add(fraction2);
        System.out.print("Сумма дробей: ");
        sum.outputData();
        Fraction sub = fraction1.subtract(fraction2);
        System.out.print("Разность дробей: ");
        sub.outputData();
        Fraction mult = fraction1.multiply(fraction2);
        System.out.print("Произведение дробей: ");
        mult.outputData();
        Fraction div = fraction1.divide(fraction2);
        System.out.print("Частное дробей: ");
        div.outputData();
    }
    private static void countCreates(){
        Human human = new Human();
        Human human2 = new Human("John Doe","01/01/2000","+7987654123","Moscow","Russia","street");
        System.out.print("Было создано " + human2.getCount() + " экземпляров класса Human");
    }
    private static void areaCalc(){
        double tr1 = AreaCalculator.triangleArea(12, 6); // основание 12, высота 6
        double tr2 = AreaCalculator.triangleArea(5, 10, 15); // стороны 5, 10, 15
        double rect = AreaCalculator.rectangleArea(7, 10);
        double square = AreaCalculator.squareArea(10);
        double rhombus = AreaCalculator.rhombusArea(5, 7);
        System.out.println("Площадь треугольника (основание/высота): " + tr1);
        System.out.println("Площадь треугольника (стороны): " + tr2);
        System.out.println("Площадь прямоугольника: " + rect);
        System.out.println("Площадь квадрата: " + square);
        System.out.println("Площадь ромба: " + rhombus);
        System.out.println("Всего расчётов: " + AreaCalculator.getCalcCount());
    }
    private static void mathFunc(){
        int arg1 = 3;
        int arg2 = 5;
        int arg3 = 10;
        int arg4 = 30;
        System.out.println("Минимальное число из " +
                arg1 + ", " +
                arg2 + ", " +
                arg3 + ", " +
                arg4 + " это - " +
                MathFunctions.min4four(arg1, arg2, arg3, arg4) + ",\n" +
                "максимальное - " +
                MathFunctions.max4four(arg1, arg2, arg3, arg4) + ",\n" +
                "среднее арифметическое - " +
                MathFunctions.avarage4four(arg1, arg2, arg3, arg4) + ",\n" +
                "а факториал числа " + arg1 + " равен " +
                MathFunctions.factorial(arg1));
    }
}



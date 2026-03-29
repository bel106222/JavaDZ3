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

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        IO.println(String.format("ДОМАШНЕЕ ЗАДАНИЕ 3"));
        for (int i = 1; i <= 12; i++) {
            System.out.println("Задание №" + i);
            switch(i)
            {
                case 1:
                    createHuman();
                    break;
                case 2:
                    createCity();
                    break;
                case 3:
                    createCountry();
                    break;
                case 4:
                    createFraction();
                    break;
                case 5:
                    countCreates();
                    break;
                case 6:
                    areaCalc();
                    break;
                case 7:
                    mathFunc();
                    break;
                case 8:
                    childs();
                    break;
                case 9:
                    foreignPassport();
                    break;
                case 10:
                    work();
                    break;
                case 11:
                    shapes();
                    break;
                case 12:
                    showArray();
                    break;
            }
        }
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
        System.out.println("Было создано " + human2.getCount() + " экземпляров класса Human");
    }
    private static void areaCalc(){
        double tr1 = AreaCalculator.triangleArea(12, 6); // основание 12, высота 6
        double tr2 = AreaCalculator.triangleArea(5, 11, 16); // стороны 5, 11, 16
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
    private static void childs(){
        Builder builder = new Builder(
                "Иванов И.И.",
                "01.01.2001",
                "+78910111213",
                "Москва",
                "Россия",
                "ул.Ленина, 1",
                "разнорабочий"
                );
        Sailor sailor = new Sailor(
                "Петров П.П.",
                "01.01.2000",
                "+78910111216",
                "Владивосток",
                "Россия",
                "ул.Мира, 1",
                "Тихоокеанский"
        );
        Pilot pilot = new Pilot(
                "Сидоров С.С.",
                "01.01.2002",
                "+78910111219",
                "Ставрополь",
                "Россия",
                "ул.Октября, 1",
                "МЧС"
        );
        System.out.println(builder.toString());
        System.out.println(sailor.toString());
        System.out.println(pilot.toString());
    }
    private static void foreignPassport(){
        Human human = new Human(
                "Иванов И.И.",
                "01.01.2001",
                "+78910111213",
                "Москва",
                "Россия",
                "ул.Ленина, 1"
        );
        List<City> cities = new ArrayList<>();
        City city = new City(
                "Вашингтон",
                "Округ Колумбия",
                "США",
                "0,7 млн.",
                "20408",
                "202");
        cities.add(city);
        Country country = new Country(
                "США",
                "Северная Америка",
                "350 млн.",
                "Вашингтон",
                "+1");
        country.setCities(cities);
        List<Visa> visa = new ArrayList<>();
        visa.add(new Visa("№1","01/01/2020", country));
        visa.add(new Visa("№2","01/01/2022", country));
        ForeignPassport fPassport = new ForeignPassport(
                human,
                "№0000001",
                "ОВД г.Москва",
                "01/01/2001",
                visa);
        System.out.println(fPassport.toString());
    }
    private static void work(){
        List<Worker> workers = new ArrayList<>();
        workers.add(new President("Иванов Иван Иванович", "1С"));
        workers.add(new Manager("Петров Пётр Петрович", "Прямые продажи"));
        workers.add(new Engineer("Сидоров Сидор Сидорович", "Java-разработка"));
        workers.add(new Security("Алексеев Алексей Алексеевич", "Вход №1"));
        for (Worker worker : workers) {
            worker.print();
        }
    }
    private static void shapes(){
        // Массив ссылок на абстрактный класс Shape
        Shape[] shapes = new Shape[4];
        // Присваиваем адреса объектов конкретных классов
        shapes[0] = new Rectangle(7, 12);
        shapes[1] = new Circle(5);
        shapes[2] = new RightTriangle(5, 7);
        shapes[3] = new Trapezoid(3, 5, 4);
        // Перебираем массив и вызываем метод для каждой фигуры
        for(Shape shape : shapes) {
            System.out.println("Фигура: " + shape.name +
                    ", идентификатор: " + System.identityHashCode(shape) +
                    ", площадь: " + shape.calculateArea());
        }
    }
    private static void showArray(){
        int[] numbers = {1, 2, 3, 4, 5};
        Array array = new Array(numbers);

        System.out.println("Вызов Print():");
        array.Print();

        System.out.println("Вызов Print(String info):");
        array.Print("Переданный массив");
    }
}



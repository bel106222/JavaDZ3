public class AreaCalculator {
    // Статическое поле для подсчёта количества вычислений площади
    private static int calcCount = 0;

    // Метод для подсчёта площади треугольника по основанию и высоте
    public static double triangleArea(double base, double height) {
        calcCount++;
        return 0.5 * base * height;
    }

    // Метод для подсчёта площади треугольника по трём сторонам (формула Герона)
    public static double triangleArea(double a, double b, double c) {
        calcCount++;
        double p = (a + b + c) / 2; // полупериметр
        return Math.sqrt(p * (p - a) * (p - b) * (p - c));
    }

    // Метод для подсчёта площади прямоугольника
    public static double rectangleArea(double width, double height) {
        calcCount++;
        return width * height;
    }

    // Метод для подсчёта площади квадрата
    public static double squareArea(double side) {
        calcCount++;
        return side * side;
    }

    // Метод для подсчёта площади ромба по диагоналям
    public static double rhombusArea(double d1, double d2) {
        calcCount++;
        return 0.5 * d1 * d2;
    }

    // Статический метод для получения количества выполненных вычислений
    public static int getCalcCount() {
        return calcCount;
    }
}

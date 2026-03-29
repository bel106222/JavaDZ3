public class RightTriangle extends Shape{
    private double sideA;
    private double sideB;
    public RightTriangle(double sideA, double sideB) {
        super("прямоугольный треугольник");
        this.sideA = sideA;
        this.sideB = sideB;
    }
    @Override
    public double calculateArea() {
        return 0.5 * sideA * sideB;
    }
}

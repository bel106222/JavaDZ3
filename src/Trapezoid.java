public class Trapezoid extends Shape{
    private double baseA;
    private double baseB;
    private double height;
    public Trapezoid(double baseA, double baseB, double height) {
        super("трапеция");
        this.baseA = baseA;
        this.baseB = baseB;
        this.height = height;
    }
    @Override
    public double calculateArea() {
        return ((baseA + baseB) / 2) * height;
    }
}

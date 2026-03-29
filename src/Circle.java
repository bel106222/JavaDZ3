public class Circle extends Shape{
    private double radius;
    public Circle(double radius) {
        super("окружность");
        this.radius = radius;
    }
    @Override
    public double calculateArea() {
        return Math.PI * radius * radius;
    }
}

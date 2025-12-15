public class Circle extends Shape {
    double radius;

    Circle(double radius) {
        this.radius = radius;
    }
    @Override
    public void area() {
        System.out.println("Area of Circle: " + Math.round(Math.PI * radius * radius));
    }
}

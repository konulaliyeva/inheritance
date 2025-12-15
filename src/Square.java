public class Square extends Shape {
    double width;
    double height;

    public Square(double width, double height) {
        this.width = width;
        this.height = height;
    }
    @Override
    public void area() {
        System.out.println("Area of Square: " + width * height);
    }
}

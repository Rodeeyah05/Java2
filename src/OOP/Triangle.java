package OOP;

public class Triangle implements Shape,Colorable,Drawable{
    double base;
    double height;
    String color;

    public Triangle(double base, double height) {
        this.base = base;
        this.height = height;
        this.color = color;
    }

    @Override
   public double area () {
        return 0.5 * base * height;
    }

    @Override
    public void display() {
        System.out.println("This is a Triangle");

    }

    @Override
    public String getColor() {
        return "";
    }

    @Override
    public void setColor(String color) {

    }

    @Override
    public void displayColor() {
        System.out.println(color);

    }

    @Override
    public void draw() {

    }
}

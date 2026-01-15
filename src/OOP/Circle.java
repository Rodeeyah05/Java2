package OOP;

public class Circle implements Shape,Colorable,Drawable{
    double radius;
    String color;

    public Circle(double radius, String color) {
        this.radius = radius;
        this.color = color;
    }


    @Override
   public double area() {
        return Math.PI * radius * radius;

    }

    @Override
    public void display() {
        System.out.println("This is a circle");

    }

    @Override
    public void setColor(String color) {
    }

    @Override
    public String getColor() {
        return this.color;

    }

    @Override
    public void displayColor() {
        System.out.println(color);
    }

    @Override
    public void draw() {
        System.out.println("Drawing this shape");
    }
}

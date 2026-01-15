public class Car {
    String model;
    String engTYpe;
    String color;
    double price;
    int year;

    public Car(String model, String engTYpe, String color, double price, int year) {
        this.model = model;
        this.engTYpe = engTYpe;
        this.color = color;
        this.price = price;
        this.year = year;
    }

    static String display(){
        return "Car model";
    }
    static String drive(){
        return "Car drive";
    }

    public static void main(String[] args) {
        Car car1 = new Car("Ford","FRD1","Red",2000,1999);

        Car car2 = new Car("BMW","BMW1","Blue",2000,1999);

        car1.display();
        System.out.println(car1.drive());

        System.out.println("\n");
        car2.display();
        System.out.println(car2.drive());
    }
}

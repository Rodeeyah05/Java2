package OOP;
import org.w3c.dom.ls.LSOutput;

import java.util.Scanner;
public class Main {
        String name = "Devinton";
        static int age = 26;

        String goOutside () {
            return "I'm going outside!";
        }

        public static void main(String[] args) {
//            // TODO Auto-generated method stub
//            Main person = new Main(); //instantiation
//
//            System.out.println("My object: " + person.name);
//            System.out.println(age);
//            System.out.println("Age field: " + age);
//            System.out.println(person.goOutside());
//
//
//            Car car1 = new Car("Mecedez", "Engine 101", 10000.00, "blue", 2020);
//            Car	car2 = new Car("Lambogini", "Engine 102", 45000.00, "purple", 2022);
//
//
//            car1.display();
//            System.out.println(car1.drive());
//
//            System.out.println("\n");
//
//            car2.display();
//            System.out.println(car2.drive());
//
//            Phone phone = new Phone("Google Pixel", 2019);
//
//            System.out.println(phone.getBrandName());
//            phone.setBrandName("Samsung");
//
//            System.out.println(phone.getBrandName());
//
//
//            //Inheritance
//            GooglePixel gPhone1 = new GooglePixel("Google", 2013, "Nexus One");
//            GooglePixel gPhone2 = new GooglePixel("Google", 2017, "Galaxy Nexus");
//            GooglePixel gPhone3 = new GooglePixel("Google", 2020, "Pixdel 2, Pixel 2 XL");
//            Samsung sPhone1 = new Samsung("Samsung", 2016, "Galaxy S23 Ultra");
//            Samsung sPhone2 = new Samsung("Samsung", 2019, "Galaxy Note 8");
//            Samsung sPhone3 = new Samsung("Samsung", 2020, "Z fold 1");
//
//            GooglePixel[] gPhones = {gPhone1, gPhone2, gPhone3};
//            Samsung[] sPhones = {sPhone1, sPhone2, sPhone3};
//
//            for(GooglePixel g : gPhones) {
//                g.message();
////			g.getBrandName();
//            }
//
//            for(Samsung s : sPhones) {
//                s.message();
////			s.getBrandName();
//            }
//
//            //Animals - Inheritance
//           Mammal dog = new Dog("German Shepherd", "Brown");
//            Mammal lion = new Lion("Lion", "Brown");
//            Animal eagle = new Eagle("Bald Eagle");
//
//            Mammal[] animals = {dog, lion};
//
//            for( Mammal m : animals) {
//                System.out.println("\nAnimal: " + m.name);
//                m.eat();
//                m.breath();
//                m.move();
//                m.makeSound();parallelogram,trapezium,cube,2d and 3d cone
//            }

            Scanner scan = new Scanner(System.in);
            System.out.println("Select shape \n1. Circle\n2. Rectangle\n3. Triangle");
            while (true) {
                int choice = scan.nextInt();
                Circle circle;
                Rectangle rectangle;
                Triangle triangle;


                switch(choice) {
                    case 1:
                        System.out.println("Enter Radius of Circle: ");
                        double radius = scan.nextDouble();
                        String color = scan.next();
                        circle = new Circle(radius,color);
                        System.out.println("Area of Circle: " + circle.area());
                        break;
                    case 2:
                        System.out.println("Enter length of Rectangle: ");
                        double length = scan.nextDouble();
                        System.out.println("Enter breadth of Rectangle:");
                        double breadth = scan.nextDouble();
                        rectangle = new Rectangle(length, breadth);
                        System.out.println("Area of Rectangle: " + rectangle.area());
                        break;
                    case 3:
                        System.out.println("Enter base of Triangle: ");
                        double base = scan.nextDouble();
                        System.out.println("Enter height of Triangle: ");
                        double height = scan.nextDouble();
                        triangle = new Triangle(base, height);
                        System.out.println("Area of Triangle: " + triangle.area());
                        break;
                    default:
                        System.out.println("Enter a valid choice....");
                }

            }
            }

}







import java.util.Scanner;

public class OopConcept {
    String name = "OopConcept";
    int age = 20;

    String goOutside (){
        return "I am going outside ";
    }

    public static void main(String[] args) {
//        OopConcept oopConcept = new OopConcept();
//        System.out.println(oopConcept.name);
//        System.out.println(oopConcept.age);
//        System.out.println(oopConcept.goOutside());




        OopConcept2 oopConcept2 = new OopConcept2();
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your car model");
        String model = sc.nextLine();
        System.out.println("Enter your car color");
        String color = sc.nextLine();
        System.out.println("Enter your car price");
        double price = sc.nextDouble();
        System.out.println("Enter your car engType");
        String engType = sc.nextLine();
        System.out.println("Your car is a BMW with a model of"+" "+ model+ " and a color of "+color+" and a price of "+price+" "+"and engine type of"+" "+engType);
    }

}

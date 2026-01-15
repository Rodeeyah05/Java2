package OOP;

public class Car {
        String model;
        String engType;
        double price;
        String color;
        int year;

        public Car(String m, String e, double p, String c, int y) {
            this.model = m;
            this.engType = e;
            this.price = p;
            this.color = c;
            this.year = y;
        }

        public String drive() {
            return "Starting my " + model + " engine....\nMove to the south south.";
        }
        public void display() {
            System.out.println("Model: " + model);
            System.out.println("Engine type: " + engType);
            System.out.println("Price: $" + price);
            System.out.println("Color: " + color);
        }

    }


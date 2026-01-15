package OOP;

public class Bird extends Vertebrates{
        public Bird(String name) {
            super(name);
        }

        public void move() {
            System.out.println(name + " is flying");
        }
        public void makeSound() {
            System.out.println(name + " chirps!");
        }

    }


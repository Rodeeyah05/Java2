package OOP;

public class Mammal extends Vertebrates{
        boolean hasHair = true;
        public Mammal(String name) {
            super(name);
        }

        public void move() {
            System.out.println(name + " is walking");
        }


        public void feedYoung() {
            System.out.println(name + " is feeding its young with milk.");
        }
        public void makeSound(){
            System.out.println(name + " is sounding");
        }
    }


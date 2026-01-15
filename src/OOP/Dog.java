package OOP;

public class Dog extends Mammal{
        String skinColor;
        public Dog(String name, String skinColor) {
            super(name);
            this.skinColor = skinColor;
        }

      public  void makeSound() {
            System.out.println(name + " is barking!!!");
        }
    }


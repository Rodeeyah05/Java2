package OOP;

public class Lion extends Mammal{
        String skinColor;
        public Lion(String name, String skinColor) {
            super(name);
            this.skinColor = skinColor;
        }

       public void makeSound() {
            System.out.println(name + " is roaring");
        }
    }


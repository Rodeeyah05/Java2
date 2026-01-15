package OOP;

public class Eagle extends Bird{
        public Eagle(String name) {
            super(name);
        }

        @Override
        public void makeSound() {
            System.out.println(name + " screeches loudly!");
        }
    }


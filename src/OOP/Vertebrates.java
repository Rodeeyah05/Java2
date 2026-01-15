package OOP;

public class Vertebrates extends Animal {
        boolean backBone = true;

        public Vertebrates(String name) {
            super(name);
        }

        public void message() {
            System.out.println("Animals based on Backbones..");
        }

        public void hasBackBone() {
            System.out.println(name + " has a backbone: " + backBone);
        }

    }


package OOP;

public class Samsung extends Phone {
        String type;
        public Samsung(String brand, int year, String type) {
            super(brand, year);
            this.type = type;
        }
        public void message() {
            System.out.println(this.getBrandName() + " - " + this.type);
            System.out.println("Meet the generational smart phone..");
        }

    }

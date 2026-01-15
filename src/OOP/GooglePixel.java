package OOP;

public class GooglePixel extends Phone {
        String type;
        public GooglePixel(String brand, int year, String type) {
            super(brand, year);
            this.type = type;
        }
        public void message() {
            System.out.println(this.getBrandName() + " - " + this.type);
            System.out.println("Meet the ultimate Google phone..");
        }
    }


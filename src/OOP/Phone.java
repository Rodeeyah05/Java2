package OOP;

public class Phone {
        private String brand;
        private int year;

        public Phone(String brand, int year) {
            this.brand = brand;
            this.year = year;
        }
        public String getBrandName() {
            return brand;
        }
        public int getYear() {
            return year;
        }
        public String setBrandName(String brand) {
            return this.brand = brand;
        }


    }


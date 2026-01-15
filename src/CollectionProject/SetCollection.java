package CollectionProject;

import java.util.HashSet;
import java.util.TreeSet;

public class SetCollection {
    public static void main(String[] args) {
        HashSet<String> set = new HashSet<String>();
        set.add("Yemi");
        set.add("Udoh");
        set.add("Esther");
        set.add("Silver");
        set.add("Yemi");

        for (String s : set) {
            System.out.println(s);
        }

        TreeSet<String> cars = new TreeSet<String>(set);
        cars.add("Volvo");
        cars.add("Ford");
        cars.add("Mazda");
        cars.add("Honda");
        cars.add("Tesla");
        for (String c : cars) {
            System.out.println(c);
        }



    }
}

package CollectionProject;

import java.util.*;

public class MapCollection {
    public static void main(String[] args) {

        HashMap<String,Integer > map = new HashMap<>();
        map.put("Yemi", 1);
        map.put("Udoh", 2);
        map.put("Esther", 3);
        map.put("Silver", 4);
        map.put("Lola", 5);

        System.out.println("Score for Yemi: " + map.get("Yemi"));

        System.out.println("Remove Esther: " + map.remove("Esther")  );

        System.out.println("Check if Silver exists: " + map.containsKey("Silver"));

        //Rendering all the keys
        for (String user : map.keySet()) {
            System.out.println(user + "=>" + map.get(user));
        }

        //Using Object
        HashMap<String,Object> users = new HashMap<>();
        HashMap<String,Object> devinton = new HashMap<>();
        HashMap<String,Object> mk = new HashMap<>();
        HashMap<String,Object> niffy = new HashMap<>();

        devinton.put("name", "Rodeeyah");
        devinton.put("email", "rodiyah@gmail.com");
        devinton.put("isAdmin", false );
        devinton.put("scores", List.of(90,70,30,50));


        mk.put("Name", "Yemi");
        mk.put("email", "yemi@gmail.com");
        mk.put("isAdmin", true);
        mk.put("scores", List.of(90,70,30,50));

        niffy.put("Name", "Yemilade");
        niffy.put("email", "yemilade@gmail.com");
        niffy.put("isAdmin", false);
        niffy.put("scores", List.of(90,70,30,50));

       users.put("devinton",devinton);
       users.put("mk", mk);
       users.put("niffy", niffy);

        for(String user: users.keySet()){
            System.out.println("\nUser: " + user);
            Map<String,Object> people = (Map<String, Object>) users.get(user);

            for(Object p : people.keySet()){
                System.out.println(p + ":" + people.get(p));
            }
        }

        //TreeMap Sorted by key
        TreeMap<String,Object> Contacts = new TreeMap<>();
        Contacts.put("Rodeeyah", "08096771956");
        Contacts.put("Maryam", "07043861174");
        Contacts.put("Rahma","07026854080");

        for(Object Contact : Contacts.keySet()){
            System.out.println(Contact + ":" + Contacts.get(Contact));
        }


        // LinkedHashMap - Ordered by insertion
      LinkedHashMap <String,String> capitalCities = new LinkedHashMap<>();
        capitalCities.put("England", "London");
        capitalCities.put("India", "New Dehli");
        capitalCities.put("France", "Paris");
        capitalCities.put("Austrailia", "Wein");

        for(Object capitalCity : capitalCities.keySet()){
            System.out.println(capitalCity + ":" + capitalCities.get(capitalCity));
        }

    }
}

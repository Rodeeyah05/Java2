package Exception;

import java.io.*;

public class Main {

    public static void main(String[] args) {
        // TODO Auto-generated method stub
////		int x = 5  // Syntax error / Compile time error
//
//        int y = 10;
//
//        //Runtime error
//        try {
//            System.out.println("result: " + y/0);
//            showName(null);
//        }catch(ArithmeticException ax) {
//            System.out.println("Integer cannot be divided by zero(0)." + ax);
//        }catch(NullPointerException npx) {
//            System.out.println(npx);
//        }finally {
//            System.out.println("");
//        }
//
//
//        try {
//            FileReader reader = new FileReader("module-info.java");
//        }catch(Exception ex) {
//
//        }
//        //Logical error
//        int b = 5;
//        int sum = y - b;
//
//        System.out.println("Logical: " + sum);

        DayOfWeek day = DayOfWeek.WEDNESDAY;
        switch (day) {
            case MONDAY:
            case TUESDAY:
            case WEDNESDAY:
            case THURSDAY:
                System.out.println("It's weekday");
                break;
                case FRIDAY:
                    System.out.println("It's friday");
                    break;
                case SATURDAY:
                case SUNDAY:
                    System.out.println("It's weekend");
                    break;
        }
        DayOfWeek index = DayOfWeek.WEDNESDAY;
        System.out.println(index.getWeekday());

        System.out.println("Name of the day "+ day.name());

        for(DayOfWeek dayOfWeek : DayOfWeek.values()) {
            System.out.println(dayOfWeek);
        }

    }

//    public static void showName (String name) {
//        System.out.println(name.toUpperCase());
//    }
}


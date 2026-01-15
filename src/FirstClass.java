import java.util.Arrays;
import java.util.Scanner;

public class FirstClass {
//    static int age ;
    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        System.out.println("Enter your age: ");
//         int age = sc.nextInt();
//        if (age >= 18 && age <= 70)  {
//            System.out.println("Do you have a Voter's Card(y/n)");
//            Scanner sc2 = new Scanner(System.in);
//            String answer = sc2.nextLine();
//            if( answer.equals("y")||answer.equals("Y")|| answer.equalsIgnoreCase("YES")) {
//                System.out.println("Enter your pollingUnit");
//                Scanner sc3 = new Scanner(System.in);
//                int pollingUnit = sc3.nextInt();
//                if (pollingUnit !=355 ) {
//                    System.out.println("You cannot vote here, Locate your pollingUnit");
//                }else{
//                    System.out.println("You can Vote");}
//            }else{
//            System.out.print("You can't place your vote");}
//        }else{
//            System.out.println("You are not qualified to vote");
//        }
//
//        for(int i = 1 ; i <= 10 ; i++) {
//            System.out.println(i + ".Welcome to java");
//        }
//        int j = 10;
//        while(j>0){
//            System.out.println(j + ".Welcome to java");
//            j--;
//        }
//        System.out.println("Enter your Username:");
//        Scanner sc4 = new Scanner(System.in);
//        String UserName = sc4.nextLine();
//        Scanner sc5 = new Scanner(System.in);
//        String role = "";
//        do{
//            System.out.println("Enter your role(admin/user):");
//            role = sc5.nextLine();
//        }while(!role.equalsIgnoreCase("admin") && !role.equalsIgnoreCase("user"));
//         if(role.equalsIgnoreCase("admin")){
//            System.out.println("Welcome" + " " + UserName + " "+ "as an Admin ");
//        } else if (role.equalsIgnoreCase("user")) {
//             System.out.println("Welcome" + " " + UserName + " " + "as a User ");
//         }

         //String method
//        String text = "If you can think it you can do it";
//        String text2 = "Hello";
//        System.out.println(text.length());
//        System.out.println(text.charAt(7));
//        System.out.println(text.contains("If"));
//        System.out.println(text.equals("Tell me"));
//        System.out.println(text.equalsIgnoreCase("Tell me"));
//        System.out.println(text.isEmpty());
//        System.out.println(text.toUpperCase());
//        System.out.println(text.toLowerCase());
//        System.out.println(text.trim());
//        System.out.println(text.replace('c','C'));
//        System.out.println(text2.compareTo("Hello"));

//Week2
        //Array
        int[] number = {1,2,3,4,5,6,7,8,9,10};
        int [] age = new int [5];
        age[0] = 28;
        age[1] = 29;
        age[2] = 30;
        age[3] = 31;
        age[4] = 32;

        System.out.println("Array Definition"+ Arrays.toString(number));
        System.out.println("Array Instatiation"+ Arrays.toString(age));

     //enhanced forLoop
        for(int num : number) {
            System.out.println( "number:"+ num);
        }
        for(int i = 0 ; i < number.length ; i++) {
            System.out.println(number[i]);
        }
        String [] seat = new String [10];
        seat[0] = "John";
        seat[7] = "Jane";
        seat[8] = "Doe";

        Arrays.toString(seat);

        System.out.println("Enter your name");
        Scanner sc = new Scanner(System.in);
        String name = sc.nextLine();

        System.out.println("Enter your seatNumber");
        int seatNumber = Integer.parseInt(sc.nextLine());

        for(int i = 0 ; i < seat.length ; i++) {
            if(seat[seatNumber]==null){
                seat[seatNumber]=name;
                System.out.println("Welcome to seat" + " "+ seatNumber+ " "+ name);
            }else if (seat[seatNumber]!=null){
                System.out.println("Sorry this seat"+ " "+seatNumber +" has been taken by" + " "+ seat[i]);
            }
            break;
        }
        System.out.println("List of seats");
        for(int i = 0 ; i < seat.length ; i++) {
            System.out.println(seat[i]);
            if(seat==null){
                System.out.println("Seat is empty");
            }
        }

        //MultiDimensional Array
        String[] qts = {"What is the Capital of Lagos",
                "What are the 3 arms of government",
                "Who was the first woman to drive a car"};
        String [][] opt = {{
            "San Fransisco", "Maryland", "Ikeja"
        },{
            "Executive", "Judiciary", "Legislative"
        },{
            "Mrs Funmi","Mrs Ayo","Mr Ade"
        }};







    }



}


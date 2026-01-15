import java.util.Scanner;

public class Assignment2 {
Scanner sc = new Scanner(System.in);
    static void printReading(String name, int age) {
        for (int i = 0; i < 4; i++) {
            System.out.println((i + 1) + ". Name: " + name + ", Age: " + age);
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String[] names = new String[4];
        int[] ages = new int[4];

        // Collect all data first
        for (int i = 0; i < 4; i++) {
            System.out.print("Enter name for person " + (i + 1) + ": ");
            names[i] = input.nextLine();

            System.out.print("Enter age for " + names[i] + ": ");
            ages[i] = input.nextInt();
            input.nextLine(); // Consume the newline
        }


        for (int i = 0; i < 4; i++) {
            printReading("Welcome"+ " "+ names[i]+" "+ "and your age is", ages[i]);
        }
    }
}
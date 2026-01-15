package FileHandling;

import java.io.*;
import java.time.LocalDate;
import java.util.Scanner;

public class Main {

        public static void main(String[] args) throws IOException {
            // TODO Auto-generated method stub

            //Creating a file
//            try {
//                File myFile = new File("TextFile.txt");
//                if(myFile.createNewFile()) {
//                    System.out.println("File created: " + myFile.getName());
//                }else {
//
//                    System.out.println("File already exists.");
//                }
//            }catch(Exception e) {
//                System.out.println("An error occurred.");
//                e.printStackTrace();
//            }
//
//            //Write to a file
//            LocalDate today = LocalDate.now();
//            try {
//                FileWriter fileWriter = new FileWriter("TextFile.txt", true);
//                fileWriter.write("This is a new day: " + today);
//                fileWriter.write("\n This is another text I am appending to this line");
//                fileWriter.close();
//                System.out.println("Successfully wrote to the file.");
//            }catch(Exception e) {
//                System.out.println("An error occurred.");
//                e.printStackTrace();
//            }
            try{
                FileReader fileReader = new FileReader("TextFile.txt");
                int ch;

                while((ch = fileReader.read()) != -1) {
                    System.out.print((char)ch);
                }
                fileReader.close();

            } catch (FileNotFoundException e) {
                throw new RuntimeException(e);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            Scanner scanner = new Scanner(System.in);
            System.out.println("\n Enter your name: ");
            String name = scanner.nextLine();
            System.out.println("Name entered successfully: "+ name);
            try {
                BufferedWriter bw = new BufferedWriter(new FileWriter("ItemFile.txt"));
                bw.write(name);
                bw.close();

            }catch (IOException e) {
                throw new RuntimeException(e);
            }
            try{
                BufferedReader br = new BufferedReader(new FileReader("ItemFile.txt"));
                System.out.println(br.readLine());
            } catch (IOException e) {
                System.out.println("An error occured");
                e.printStackTrace();
            }
            try{
                File dfile = new File("ItemFile.txt");
               if(dfile.delete()){
                   System.out.println("File deleted successfully");
               }else{
                   System.out.println("File not found");
               }
            } catch (Exception e) {
                throw new RuntimeException(e);
            }


        }

    }


import org.w3c.dom.ls.LSOutput;

import java.util.Scanner;

public class Method {
    public static void greet( int age) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your name");
        String name = sc.nextLine();
        System.out.println("Hello " + name + ", you are " + age + " years old");
    }



    static void calc(double num1,double num2,char op){
       double result = 0;
        switch (op) {
            case '*':
                result = 5*5;
                break;
            case '+':
                result = 5+5;
                break;
            case '-':
                result = 5-5;
                break;
            case '/':
                 result = 5/5;
                 break;
        }
        System.out.printf("The result is: %.2f " ,  result);
    }




    public static void main(String[] args) {
        calc(5,5,'+');
    }

}

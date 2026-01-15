package newapp;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.function.Supplier;

interface Message{
    void show();
}
interface Calculator{
    int add(int a,int b);
}

public class Main {
    public static void main(String[] args) {

        Calculator addNum = new Calculator() {
            @Override
            public int add(int a, int b) {
                return a+b;
            }
        };
        System.out.println("Without Lamda"+" "+ addNum.add(1,2));

        Calculator addNumLam = (a,b)-> a+b;
        System.out.println("With Lamda"+" "+ addNumLam.add(1,2));

        List<Integer> numbers = new ArrayList<>();
        numbers.add(5);
        numbers.add(1);
        numbers.add(2);
        numbers.add(3);
        numbers.add(4);
        numbers.add(5);
        int sum = 0;
        for (Integer number : numbers) {
            sum += number;
        }

        int [] list = {10,20,30,40,50};


        int newSum = Arrays.stream(list).sum();
        System.out.println("Sum is: " + newSum);
        System.out.println("The Sum of Array" + " :"+ sum);


        Message text = new Message(){

            @Override
            public void show() {
                System.out.println ("This is anonymous class");
            }
        };
        text.show();
        Message info = ()->
            System.out.println ("Lambda is used as a shorthand for methods");

        Predicate<Integer> isEven = x  -> x%2==0;
        System.out.println("Predicate:" + isEven.test(20));

        Consumer<String> printer = s -> System.out.println(s);
        printer.accept("Aptech");

        Supplier<Double> random = () ->Math.random();
        System.out.println(random.get());



    }

}

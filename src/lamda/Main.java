package lamda;

import java.util.function.BiFunction;

public class Main {

    public static void main(String[] args) {

        BiFunction<Integer,Integer,Integer> sum = (number1, number2) -> number1 + number2;
        System.out.println(sum.apply(1, 1));

    }
}
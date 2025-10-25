package function_interface;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

class Numbers {
    private double number1;
    private double number2;

    public double getNumber1() {
        return number1;
    }

    public double getNumber2() {
        return number2;
    }

    public void setNumber1(double number1) {
        this.number1 = number1;
    }

    public void setNumber2(double number2) {
        this.number2 = number2;
    }
}


public class Main {
    public static void main(String[] args) {
        // Function <Input Type, Return Type>
        // Basic 
        Function<Integer,Double> result = (input) -> input / 2.0;
        System.out.println(result.apply(200));
        
        //Advanced
        var number = new Numbers();
        number.setNumber1(1000);
        number.setNumber2(200);

        Double sum = calculate(number, "+");
        System.out.println(sum);

        Double diff = calculate(number, "-");
        System.out.println(diff);

        Double mul = calculate(number, "*");
        System.out.println(mul);

        Double qou = calculate(number, "/");
        System.out.println(qou);
        
        // chaining of function
        Function<Double,Double> addTen = (input) -> input + 10;
        Function<Double,Double> multiplyByTen = (input) -> input * 10;
        Function<Double,Double> calculateResult = addTen.andThen(multiplyByTen);
        Double chainResult = calculateResult.apply(100.00);
        System.out.println("Chain Result: " + chainResult.toString());
        
    }

    // Declare a generic method
    // <T> before the return type declares a type parameter named T for the method.
    //T as the return type means the method will return a value of type T.
    public static <T> T calculate(Numbers number, String operator){
        Map<String, Function<Numbers,Double>> operatorFactory = new HashMap<>();
        operatorFactory.put("+", (num) -> num.getNumber1() + num.getNumber2());
        operatorFactory.put("-", (num) -> num.getNumber1() - num.getNumber2());
        operatorFactory.put("*", (num) -> num.getNumber1() * num.getNumber2());
        operatorFactory.put("/", (num) -> num.getNumber1() / num.getNumber2());
        // cast to type
        return (T) operatorFactory.get(operator).apply(number);
    }
}

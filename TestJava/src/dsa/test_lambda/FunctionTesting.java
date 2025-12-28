package dsa.test_lambda;

import java.util.function.Function;

public class FunctionTesting {

    public int findLength(String str) {
        return str.length();
    }

    public static void main(String[] args) {
        System.out.printf("testing function");
        FunctionTesting functionTesting = new FunctionTesting();
        int value = functionTesting.methodUsingFunction("Gaurav", functionTesting::findLength);
        System.out.printf("value=%d", value);
    }

    public <T,R>  R methodUsingFunction(T name, Function<T,R> function){

        return function.apply(name);

    }
}

public class AutoPromoteTest {

    public static void main(String[] args) {

        // Small whole-number type.
        byte b = 42;

        // char stores one character.
        char c = 'a';

        // short stores a whole number.
        short s = 1024;

        // int is the standard whole-number type.
        int i = 50000;

        // float stores a decimal and requires f.
        float f = 5.67f;

        // double stores a decimal value.
        double d = .1234;


        // Java automatically promotes the different data types
        // while evaluating this expression.
        double result = (f * b) + (i / c) - (d * s);


        // Prints the final result after all automatic promotions.
        System.out.println("result = " + result);
    }
}
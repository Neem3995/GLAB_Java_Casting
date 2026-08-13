public class AutoTypeConversion {

    public static void main(String[] args) {

        // int stores a whole number.
        int x = 20;

        // double stores a decimal value.
        double y = 40.5;

        // long stores larger whole-number values.
        long p = 30;

        // float stores decimal values and requires the f suffix.
        float q = 10.60f;


        // This would cause an error because x + y produces a double.
        // Java will not automatically place a double result inside an int.
        // int z = x + y;


        // x is automatically promoted from int to double.
        // The result is therefore stored as a double.
        double z = x + y;

        System.out.println("Sum of two numbers: " + z);


        // This would cause an error because p - q produces a float.
        // Java will not automatically convert the float result into a long.
        // long r = p - q;


        // p is automatically promoted from long to float.
        // The result can therefore be stored as a float.
        float r = p - q;

        System.out.println("Subtraction of two numbers: " + r);
    }
}
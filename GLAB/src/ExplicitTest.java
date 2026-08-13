public class ExplicitTest {

    public static void main(String[] args) {

        // Original decimal value.
        double d = 100.04;


        // Explicitly converts the double into a long.
        // The decimal portion is removed.
        long l = (long) d;


        // Explicitly converts the long into an int.
        int i = (int) l;


        // Display each value after conversion.
        System.out.println("Double value " + d);
        System.out.println("Long value " + l);
        System.out.println("Int value " + i);


        // Declare a byte variable.
        byte b;

        // int value that is larger than the normal positive byte range.
        int z = 257;

        // Decimal value used for additional casting examples.
        double dou = 323.142;


        System.out.println("Conversion of int to byte.");


        // Explicitly converts the int into a byte.
        b = (byte) z;

        System.out.println("z = " + z + " b = " + b);


        System.out.println("Conversion of double to int.");


        // Explicitly converts the double into an int.
        // The fractional portion is removed.
        z = (int) dou;

        System.out.println("dou = " + dou + " b = " + z);


        System.out.println("Conversion of double to byte.");


        // Explicitly converts the double into a byte.
        // The fractional portion is lost and the value is narrowed
        // to what can be represented by a byte.
        b = (byte) dou;

        System.out.println("dou = " + dou + " b = " + b);
    }
}

/**
 * Write a description of class Imprecision here.
 *
 * @author Thomas Dang
 * @date 8/31/2025
 * @version v1.0
 */
public class Imprecision
{
    // instance variables - replace the example below with your own
    double x = 12345.6789e20;
    double y = 1/x;
    double z = x*y;

    /**
     * Constructor for objects of class Imprecision
     */
    public static void main (String args [])
    {
        // initialise instance variables
        double x = 12345.6789e200;
        double y = 1/x;
        double z = x*y;
        System.out.println("The value of x is: " + x);
        System.out.println("The value of y is: "+ y);
        System.out.println("The value of z (x*y) is: " + z);
        System.out.print("The value of 1 - z is: " + (1 - z));
    }
}
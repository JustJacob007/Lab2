
/**
 * This program will show imprecisions when using large numbers.
 * @author Jacob Gerbasi, jgerbasi@student.sdccd.edu
 * @version v1.0
 * @since 9/2/2025
 */
public class Imprecision
{
    public static void main (String[] args){
        ////Variables
        //Initialize double var x to 12345.6789e200
        double x = 12345.6789e200;
        //create double vars for y and z
        double y, z;
        
        ////Operations
        y = 1/x;
        z = x*y;
        
        ////Output
        System.out.println("The value of x is: " + x);
        System.out.println("The value of y is: " + y);
        System.out.println("The value of z is: " + z);
        System.out.println("The value of 1-z is: " + (1-z));
    }
}